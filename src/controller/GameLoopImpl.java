package controller;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.paint.Color;
import model.Bullet;
import model.Direction;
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
    private static final int TARGET_FPS = 60;
    private static final int MSWAIT = 5;
    private long lastLoop = System.nanoTime();
    private final int optimalTime = SECONDNANO / TARGET_FPS;
    private int lastFpsCounter;
    private int fps;
    private boolean running;
    private Thread thread;
    private GameModel gm = GameModel.getGameModel();
    private List<ModelWrapper> mwdynamic = new ArrayList<>();
    private List<ModelWrapper> mwstatic = new ArrayList<>();

    /**
     * Resets GameModel.
     */
    public GameLoopImpl() {
        gm.reset();
        ControllerImpl.get().getGameView().gameStarted();
    }

    @Override
    public synchronized void start() {
        if (!running) {
            running = true;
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
                ControllerImpl.get().getGameView().setFPS(fps);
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
        gm.update(ControllerImpl.get().getObserverMovements(), ControllerImpl.get().getObserverShoot(), delta);

    }

    private void render() {

        if (gm.roomChanged()) {
            try {

                mwstatic.clear();

                for (HitboxRectangle elem : gm.getMap().getCurrentRoom().getWalls()) {
                    mwstatic.add(new ModelWrapperImpl(elem, Color.GREY));
                }

                for (Direction elem : gm.getMap().getCurrentRoom().getDoors()) {
                    mwstatic.add(new ModelWrapperImpl(StandardRoom.getDoor(elem), Color.SANDYBROWN));
                }

                ControllerImpl.get().getGameView().setStaticCollection(mwstatic);

                Thread.sleep(1000);
                lastLoop = System.nanoTime();
            } catch (Exception e) {
                System.out.println();
            }
        }

        mwdynamic.clear();
        mwdynamic.add(new ModelWrapperImpl(gm.getPlayer().getHitbox(), Color.FORESTGREEN));

        for (Bullet elem : gm.getBullets()) {
            mwdynamic.add(new ModelWrapperImpl(elem.getHitbox(), Color.CORNFLOWERBLUE));
        }

        if ((gm.getMap().getCurrentRoom().getEnemies().size() > 0)) {
            mwdynamic.add(new ModelWrapperImpl(gm.getMap().getCurrentRoom().getEnemies().iterator().next().getHitbox(),
                    Color.RED));
        }

        ControllerImpl.get().getGameView().setDynamicCollection(mwdynamic);

        ControllerImpl.get().getGameView().setPlayerLife(gm.getPlayer().getLife());
    }

    private void checkEndGame() {
        if (gm.isGameOver()) {
            ControllerImpl.get().gameOver();
        }
    }

}
