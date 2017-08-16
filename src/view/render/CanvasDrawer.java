package view.render;

import controller.ModelWrapper;
import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import view.GameViewImpl;
import view.MainGUI;

/**
 * Class needed to separate render from game controller.
 */
public class CanvasDrawer {
    private static final int SLEEP = 1000 / 60;
    private static final int MODEL_WIDTH = 1600;

    /**
     * View needs to draw on canvas using different speed from controller's game loop.
     * 
     * @param c
     *          the canvas where to draw contents provided from controller.
     */
    public CanvasDrawer(final Canvas c) {
        new AnimationTimer() {
            private int fpsCount = 0;
            private long time = System.currentTimeMillis();
            private GraphicsContext gc = c.getGraphicsContext2D();
            private double scale = MainGUI.get().getWidth() / MODEL_WIDTH;

            public void handle(final long currentNanoTime) {
                fpsCount++;

                gc.setFill(Color.AQUA);
                gc.fillRect(0, 0, c.getWidth(), c.getHeight());
                gc.setFill(Color.RED);

                for (final ModelWrapper elem : GameViewImpl.getObjects()) {
                    gc.fillOval(
                            (elem.getX() - elem.getSprite() / 2) * scale, 
                            (elem.getY() - elem.getSprite() / 2) * scale, 
                            elem.getSprite() * scale, 
                            elem.getSprite() * scale);
                }

                try {
                    Thread.sleep(SLEEP);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                if (System.currentTimeMillis() - time > 1000) {
                    //System.out.println("True FPS:" + fpsCount);
                    fpsCount = 0;
                    time = System.currentTimeMillis();
                }
            }
        }.start();

    }
}
