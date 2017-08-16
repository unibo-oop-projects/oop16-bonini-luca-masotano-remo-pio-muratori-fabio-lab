package view.render;

import controller.ModelWrapper;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import view.GameViewImpl;
import view.MainGUI;

/**
 * Class needed to separate render from game controller.
 */
public class CanvasDrawer {
    private static final int MODEL_WIDTH = 1600;
    private static final double SCALE = MainGUI.get().getWidth() / MODEL_WIDTH;
    private static GraphicsContext gc;
    /**
     * View needs to draw on canvas using different speed from controller's game loop.
     * 
     * @param c
     *          the canvas where to draw contents provided from controller.
     */
    public CanvasDrawer(final Canvas c) {
        gc = c.getGraphicsContext2D();
    }

    public static void draw() {
        gc.setFill(Color.MAGENTA);
        gc.fillRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
        gc.setFill(Color.LIME);
        for (final ModelWrapper elem : GameViewImpl.getObjects()) {
            gc.fillOval(
                    (elem.getX() - elem.getSprite() / 2) * SCALE, 
                    (elem.getY() - elem.getSprite() / 2) * SCALE, 
                    elem.getSprite() * SCALE, 
                    elem.getSprite() * SCALE);
        }

    }
}
