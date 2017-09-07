package controller;

import java.util.ArrayList;
import java.util.List;

import javafx.application.Platform;
import javafx.scene.paint.Color;
import model.Bullet;
import model.Direction;
import model.Enemy;
import model.GameModel;
import model.HitboxRectangle;
import model.StandardRoom;
import util.Log;

/**
 * Implements interface GameController.
 */
public class GameLoopImpl implements GameLoop, Runnable {

    private static final int SECONDNANO = 1000000000;
    private static final int SECONDMICRO = 1000000;
    private int targetFps;
    private static final int MSWAIT = 5;
    private long lastLoop = System.nanoTime();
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
     * Resets GameModel.
     */
    public GameLoopImpl() {
        gm = GameModel.getGameModel();
        gm.reset();

    }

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
            final double delta = updateLength / ((double) optimalTime);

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
                    mwstatic.add(new ModelWrapperImpl(elem, Color.GREY));
                }

                for (Direction elem : gm.getMap().getCurrentRoom().getDoors()) {
                    mwstatic.add(new ModelWrapperImpl(StandardRoom.getDoor(elem), Color.SANDYBROWN));
                }

                Platform.runLater(() -> ControllerImpl.get().getGameView().setStaticCollection(mwstatic));

            } catch (Exception e) {
                System.out.println();
            }
        }

        mwdynamic.clear();
        mwdynamic.add(new ModelWrapperImpl(gm.getPlayer().getHitbox(), Color.FORESTGREEN));

        for (Bullet elem : gm.getBullets()) {
            mwdynamic.add(new ModelWrapperImpl(elem.getHitbox(), Color.CORNFLOWERBLUE));
        }

        for (Enemy elem : gm.getMap().getCurrentRoom().getEnemies()) {
            mwdynamic.add(new ModelWrapperImpl(elem.getHitbox(), Color.RED));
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
