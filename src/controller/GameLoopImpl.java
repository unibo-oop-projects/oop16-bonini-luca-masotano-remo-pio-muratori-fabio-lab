package controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javafx.application.Platform;
import model.Direction;
import model.GameModel;
import model.entities.Bullet;
import model.entities.Enemy;
import model.hitbox.HitboxRectangle;
import model.map.MyRoom;
import model.map.StandardRoom;
import util.Log;
import util.Pair;
import static util.ImageLoader.ImageID;;

/**
 * 
 */
public class GameLoopImpl implements GameLoop, Runnable {

    private static final int SECONDNANO = 1000000000;
    private static final int SECONDMICRO = 1000000;
    private int targetFps;
    private static final int MSWAIT = 5;
    private long lastLoop;
    private int optimalTime;
    private int lastFpsCounter;
    private int fps;
    private boolean running;
    private Thread thread;
    private GameModel gm;
    private boolean loadCheck = false;
    private boolean firstloop = true;
    private boolean doorclosed = true;
    private List<ModelWrapper> mwdynamic = new ArrayList<>();
    private List<ModelWrapper> mwstatic = new ArrayList<>();
    private Map<Pair<Integer, Integer>, ImageID> map = new HashMap<>();

    /**
     * @param gm
     *            GameModel
     */
    public GameLoopImpl(final GameModel gm) {
        this.gm = gm;

    }

    @Override
    public synchronized void start() {
        if (!running) {
            targetFps = ControllerImpl.get().getGameView().getFPSSelected();
            optimalTime = SECONDNANO / targetFps;
            loadCheck = true;
            running = true;
            lastLoop = System.nanoTime();
            thread = new Thread(this, "Game Loop");
            thread.start();
        }
    }

    @Override
    public synchronized void stop() {
        if (running) {
            running = false;
            try {
                thread.join(MSWAIT);
            } catch (InterruptedException e) {
                Log.getLog().write("Exception GameController ThreadJoin" + e.getMessage());
            }
        }
    }

    @Override
    public void run() {

        while (running) {

            final long now = System.nanoTime();
            final long updateLength = now - lastLoop;
            lastLoop = now;
            final double delta = updateLength / ((double) SECONDNANO / 60);

            lastFpsCounter += updateLength;
            fps++;

            if (lastFpsCounter >= SECONDNANO) {
                int temp = fps;
                Platform.runLater(() -> ControllerImpl.get().getGameView().setFPS(temp));
                lastFpsCounter = 0;
                fps = 0;
            }

            update(delta);
            render();
            checkEndGame();

            if (!firstloop) {
                try {
                    Thread.sleep((lastLoop - System.nanoTime() + optimalTime) / SECONDMICRO);
                } catch (Exception e) {
                    Log.getLog().write("Exception GameController ThreadSleep: " + e.getMessage());
                }
            }

            firstloop = false;
        }

    }

    private void update(final double delta) {
        gm.update(new ArrayList<Direction>(ControllerImpl.get().getObserverMovements()),
                new ArrayList<Direction>(ControllerImpl.get().getObserverShoot()), delta);

    }

    private void render() {

        if (gm.roomChanged() || loadCheck) {
            renderMap();
            staticRender();
            doorclosed = true;
        }

        if (gm.getMap().getCurrentRoom().getEnemies().size() == 0 && doorclosed) {
            staticRender();
            doorclosed = false;
            ControllerImpl.get().save();
        }

        dynamicRender();

    }

    private void checkEndGame() {
        if (gm.isGameOver()) {
            ControllerImpl.get().gameOver();
        }
    }

    private void staticRender() {
        if (!loadCheck) {
            Platform.runLater(() -> ControllerImpl.get().getGameView().roomChanging());
        }

        loadCheck = false;

        mwstatic.clear();

        for (HitboxRectangle elem : gm.getMap().getCurrentRoom().getWalls()) {
            if (elem.getWidth() > elem.getHeight()) {
                mwstatic.add(new ModelWrapperImpl(elem, ImageID.HORIZONTAL_WALL));

            } else {
                mwstatic.add(new ModelWrapperImpl(elem, ImageID.VERTICAL_WALL));

            }
        }

        for (Direction elem : gm.getMap().getCurrentRoom().getDoors()) {
            if (elem.equals(Direction.UP)) {
                mwstatic.add(new ModelWrapperImpl(StandardRoom.getDoor(elem),
                        gm.getMap().getCurrentRoom().getEnemies().size() != 0 ? ImageID.NORTH_DOOR
                                : ImageID.NORTH_DOOR_OPEN));
            }
            if (elem.equals(Direction.RIGHT)) {
                mwstatic.add(new ModelWrapperImpl(StandardRoom.getDoor(elem),
                        gm.getMap().getCurrentRoom().getEnemies().size() != 0 ? ImageID.EAST_DOOR
                                : ImageID.EAST_DOOR_OPEN));
            }
            if (elem.equals(Direction.DOWN)) {
                mwstatic.add(new ModelWrapperImpl(StandardRoom.getDoor(elem),
                        gm.getMap().getCurrentRoom().getEnemies().size() != 0 ? ImageID.SOUTH_DOOR
                                : ImageID.SOUTH_DOOR_OPEN));
            }
            if (elem.equals(Direction.LEFT)) {
                mwstatic.add(new ModelWrapperImpl(StandardRoom.getDoor(elem),
                        gm.getMap().getCurrentRoom().getEnemies().size() != 0 ? ImageID.WEST_DOOR
                                : ImageID.WEST_DOOR_OPEN));
            }
        }

        Platform.runLater(() -> ControllerImpl.get().getGameView().setStaticCollection(mwstatic));
    }

    private void dynamicRender() {
        mwdynamic.clear();

        for (Bullet elem : gm.getBullets()) {
            mwdynamic.add(new ModelWrapperImpl(elem.getHitbox(), ImageID.BULLET));
        }

        if (!gm.getMap().isBossRoom()) {
            for (Enemy elem : gm.getMap().getCurrentRoom().getEnemies()) {
                mwdynamic.add(new ModelWrapperImpl(elem.getHitbox(), ImageID.ENEMY_SOLDIER));
            }

            mwdynamic.add(new ModelWrapperImpl(gm.getPlayer().getHitbox(), ImageID.PLAYER));
        } else {

            for (Enemy elem : gm.getMap().getCurrentRoom().getEnemies()) {
                mwdynamic.add(new ModelWrapperImpl(elem.getHitbox(), ImageID.BOSS));
            }

            mwdynamic.add(new ModelWrapperImpl(gm.getPlayer().getHitbox(), ImageID.PLAYER2));
        }

        Platform.runLater(() -> ControllerImpl.get().getGameView().setDynamicCollection(new ArrayList<>(mwdynamic)));

        Platform.runLater(() -> ControllerImpl.get().getGameView().setPlayerLife(gm.getPlayer().getLife()));
    }

    private void renderMap() {
        map.clear();
        recursiveExplore(gm.getMap().getCurrentRoom(), null, 0, 0);
        Platform.runLater(
                () -> ControllerImpl.get().getGameView().setMap(new HashMap<Pair<Integer, Integer>, ImageID>(map)));
    }

    private void recursiveExplore(final MyRoom currRoom, final Direction dir, final int x, final int y) {
        // check the presence of the same room in the map (basic loop avoidance)
        for (Pair<Integer, Integer> elem : map.keySet()) {
            if (elem.equals(new Pair<Integer, Integer>(x, y))) {
                return;
            }
        }
        // assign a different color to a room based on differen parameters
        if (currRoom.equals(gm.getMap().getCurrentRoom())) {
            map.put(new Pair<Integer, Integer>(x, y), ImageID.CURRENT_ROOM);
        } else if (currRoom.getEnemies().size() == 0) {
            map.put(new Pair<Integer, Integer>(x, y), ImageID.CHECKED_ROOM);
        } else {
            map.put(new Pair<Integer, Integer>(x, y), ImageID.UNCHECKED_ROOM);
        }
        // recursion (prevent entering the room of origin, optimization); rooms with a
        // single door are also ignored.
        for (Direction elem : currRoom.getDoors()) {
            if (elem != dir) {
                switch (elem) {
                case UP:
                    recursiveExplore(gm.getMap().getAllRooms().get(currRoom.getConnection(Direction.UP)),
                            Direction.DOWN, x, y - 1);
                    break;
                case DOWN:
                    recursiveExplore(gm.getMap().getAllRooms().get(currRoom.getConnection(Direction.DOWN)),
                            Direction.UP, x, y + 1);
                    break;
                case LEFT:
                    recursiveExplore(gm.getMap().getAllRooms().get(currRoom.getConnection(Direction.LEFT)),
                            Direction.RIGHT, x - 1, y);
                    break;
                case RIGHT:
                    recursiveExplore(gm.getMap().getAllRooms().get(currRoom.getConnection(Direction.RIGHT)),
                            Direction.LEFT, x + 1, y);
                    break;
                default:
                    break;
                }
            }
        }
    }

    @Override
    public boolean isRunning() {
        return running;
    }

}
