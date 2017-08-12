package controller;

import java.util.Arrays;
import java.util.TreeSet;

import com.sun.javafx.geom.Point2D;

import model.Entity;
import model.GameModel;
import model.Player;
import view.GameView;
import view.GameViewImpl;

import util.Log;

/**
 * Implements interface GameController.
 */
public class GameControllerImpl implements GameController, Runnable {

    private static final int SECONDNANO = 1000000000;
    private static final int SECONDMICRO = 1000000;
    private static final int TARGET_FPS = 60;
    private long lastLoop = System.nanoTime();
    private final int optimalTime = SECONDNANO / TARGET_FPS;
    private int lastFpsCounter;
    private int fps;
    private boolean running;
    private Thread thread;
    private final Point2D ugo = new Point2D(100, 100);
    private GameModel gm = new GameModel();

    @Override
    public void save() {
        // TODO Auto-generated method stub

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
                thread.join();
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
                System.out.println("fps: " + fps);
                lastFpsCounter = 0;
                fps = 0;
            }

            System.out.println(Arrays.asList(InputHandlerImpl.getInputs()));
            update();
            render();

            try {
                Thread.sleep((lastLoop - System.nanoTime() + optimalTime) / SECONDMICRO);
            } catch (Exception e) {
                Log.getLog().write("Exception GameController ThreadSleep: " + e.getMessage());
            }
        }

    }

    private void update() {

        gm.update(InputHandlerImpl.getInputs(), false);
    }

    private void render() {

        final GameView ivan = new GameViewImpl();

        ivan.setStaticCollection(new TreeSet<Entity>(Arrays.asList(gm.getPlayer())));

    }

}
