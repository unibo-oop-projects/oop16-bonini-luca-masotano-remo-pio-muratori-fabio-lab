package controller;

/**
 * Implements interface GameController.
 */
public class GameControllerImpl implements GameController {

    private static final int SECONDNANO = 1000000000;
    private static final int SECONDMICRO = 1000000;

    @Override
    public void gameLoop() {
        long lastLoop = System.nanoTime();
        final int targetFps = 60;
        final int optimalTime = SECONDNANO / targetFps;
        int lastFpsCounter = 0;
        int fps = 0;
        boolean running = false;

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

            //update(delta);

            try {
                Thread.sleep((lastLoop - System.nanoTime() + optimalTime) / SECONDMICRO);
            } catch (Exception e) {
                System.err.println(e);
            }
        }

    }

    @Override
    public void save() {
        // TODO Auto-generated method stub

    }

}
