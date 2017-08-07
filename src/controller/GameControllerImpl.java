package controller;

/**
 * Implements interface GameController.
 */
public class GameControllerImpl implements GameController {

    private final int SECONDNANO = 1000000000;
    private final int SECONDMICRO = 1000000;

    @Override
    public void gameLoop() {
        long lastLoop = System.nanoTime();
        final int targetFps = 60;
        final int optimalTime = SECONDNANO / targetFps;
        final int lastFpsCounter = 0;
        final int fps = 0;

        while (running) {

            long now = System.nanoTime();
            long updateLength = now - lastLoop;
            lastLoop = now;
            double delta = updateLength / ((double) optimalTime);

            lastFpsCounter += updateLength;
            fps++;

            if (lastFpsCounter >= SECONDNANO) {
                System.out.println("fps: " + fps);
                lastFpsCounter = 0;
                fps = 0;
            }

            update(delta);
            
            try {
                Thread.sleep((lastLoop - System.nanoTime() + optimalTime) / SECONDMICRO)
            };
        }

    }

    @Override
    public void save() {
        // TODO Auto-generated method stub

    }

}
