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
    private static double scale;
    private static Canvas canvas;
    private static final int STROKE_WIDTH = 5;
    /**
     * View needs to draw on canvas using different speed from controller's game loop.
     * 
     * @param c
     *          the canvas where to draw contents provided from controller.
     */
    public CanvasDrawer(final Canvas c) {
        canvas = c;
        scale = c.getWidth() / MODEL_WIDTH;
    }

    /**
     * Each frame calls GameViewImpl to get the collection of objects to be rendered.
     */
    public static void draw() {

        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
        gc.setStroke(Color.LIME);

        gc.setLineWidth(STROKE_WIDTH);
        for (final ModelWrapper elem : GameViewImpl.getDynamicCollection()) {
            gc.strokeOval(
                    (elem.getX() - elem.getWidth() / 2) * scale, 
                    (elem.getY() - elem.getHeight() / 2) * scale, 
                    elem.getWidth() * scale, 
                    elem.getHeight() * scale);
        }
        for (final ModelWrapper elem : GameViewImpl.getStaticCollection()) {
            gc.strokeRect(
                    elem.getX() * scale, 
                    elem.getY() * scale, 
                    elem.getWidth() * scale, 
                    elem.getHeight() * scale);
        }
    }
}
