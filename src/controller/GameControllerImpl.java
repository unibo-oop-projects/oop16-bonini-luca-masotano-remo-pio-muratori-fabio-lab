package controller;

import util.Log;

/**
 * Implements interface GameController.
 */
public class GameControllerImpl extends Thread implements GameController {

    private static final int SECONDNANO = 1000000000;
    private static final int SECONDMICRO = 1000000;
    private long lastLoop = System.nanoTime();
    private static final int TARGET_FPS = 60;
    private final int optimalTime = SECONDNANO / TARGET_FPS;
    private int lastFpsCounter;
    private int fps;
    private boolean running;
    // private Thread thread;

    @Override
    public void save() {
        // TODO Auto-generated method stub

    }

    /*
     * @Override public synchronized void start() {
     * 
     * running = true;
     * 
     * thread = new Thread(this, "gameloop"); thread.start(); }
     * 
     * @Override public synchronized void stop() {
     * 
     * running = false;
     * 
     * try { thread.join(); } catch (InterruptedException e) {
     * System.err.println(e); }
     * 
     * }
     */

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

            // update(delta);

            try {
                Thread.sleep((lastLoop - System.nanoTime() + optimalTime) / SECONDMICRO);
            } catch (Exception e) {
                Log.getLog().write("GameController: " + e.getMessage());
            }
        }

    }

    @Override
    public boolean isRunning() {

        return running;
    }

    @Override
    public void setRunning(final boolean set) {

        if (set) {
            running = true;
        } else {
            running = false;
        }

    }

}
