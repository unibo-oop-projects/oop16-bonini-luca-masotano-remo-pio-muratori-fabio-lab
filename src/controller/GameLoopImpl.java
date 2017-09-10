package controller;

import java.util.ArrayList;
import java.util.List;

import javafx.application.Platform;
import javafx.scene.paint.Color;
import model.Direction;
import model.GameModel;
import model.entities.Bullet;
import model.entities.Enemy;
import model.hitbox.HitboxRectangle;
import model.map.StandardRoom;
import util.Log;

/**
 * Implements interface GameController.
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
    private List<ModelWrapper> mwdynamic = new ArrayList<>();
    private List<ModelWrapper> mwstatic = new ArrayList<>();
    private boolean loadCheck;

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
            running = true;
            loadCheck = true;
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

            try {
                Thread.sleep((lastLoop - System.nanoTime() + optimalTime) / SECONDMICRO);
            } catch (Exception e) {
                Log.getLog().write("Exception GameController ThreadSleep: " + e.getMessage());
            }
        }

    }

    private void update(final double delta) {
        gm.update(new ArrayList<Direction>(ControllerImpl.get().getObserverMovements()),
                ControllerImpl.get().getObserverShoot(), delta);

    }

    private void render() {

        if (gm.roomChanged() || loadCheck) {

            if (loadCheck) {
                Platform.runLater(() -> ControllerImpl.get().getGameView().setMap(gm.getMap()));
            } else {
                Platform.runLater(() -> ControllerImpl.get().getGameView().roomChanging());
            }

            loadCheck = false;

            try {

                ControllerImpl.get().save(gm);

                mwstatic.clear();

                for (HitboxRectangle elem : gm.getMap().getCurrentRoom().getWalls()) {
                    if (elem.getWidth() > elem.getHeight()) {
                        mwstatic.add(new ModelWrapperImpl(elem, "wallhorizontal.png"));

                    } else {
                        mwstatic.add(new ModelWrapperImpl(elem, "wallvertical.png"));

                    }
                }

                for (Direction elem : gm.getMap().getCurrentRoom().getDoors()) {
                    if (elem.equals(Direction.UP)) {
                        mwstatic.add(new ModelWrapperImpl(StandardRoom.getDoor(elem), "doorup.png"));
                    }
                    if (elem.equals(Direction.RIGHT)) {
                        mwstatic.add(new ModelWrapperImpl(StandardRoom.getDoor(elem), "doorright.png"));
                    }
                    if (elem.equals(Direction.DOWN)) {
                        mwstatic.add(new ModelWrapperImpl(StandardRoom.getDoor(elem), "doordown.png"));
                    }
                    if (elem.equals(Direction.LEFT)) {
                        mwstatic.add(new ModelWrapperImpl(StandardRoom.getDoor(elem), "doorleft.png"));
                    }
                }

                Platform.runLater(() -> ControllerImpl.get().getGameView().setStaticCollection(mwstatic));

            } catch (Exception e) {
                System.out.println();
            }
        }

        mwdynamic.clear();
        mwdynamic.add(new ModelWrapperImpl(gm.getPlayer().getHitbox(), "player.png"));

        for (Bullet elem : gm.getBullets()) {
            mwdynamic.add(new ModelWrapperImpl(elem.getHitbox(), "bullet.png"));
        }

        for (Enemy elem : gm.getMap().getCurrentRoom().getEnemies()) {
            mwdynamic.add(new ModelWrapperImpl(elem.getHitbox(), "enemy.png"));
        }

        Platform.runLater(() -> ControllerImpl.get().getGameView().setDynamicCollection(new ArrayList<>(mwdynamic)));

        Platform.runLater(() -> ControllerImpl.get().getGameView().setPlayerLife(gm.getPlayer().getLife()));
    }

    private void checkEndGame() {
        if (gm.isGameOver()) {
            ControllerImpl.get().gameOver();
        }
    }

}
