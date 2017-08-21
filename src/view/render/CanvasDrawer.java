package view.render;

import java.util.Objects;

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
    private static final int STROKE_WIDTH = 5;
    
    private double scale;
    private Canvas canvas;
    
    private static CanvasDrawer singleton;
    
    
    /**
     * View needs to draw on canvas using different speed from controller's game loop.
     * 
     * @param c
     *          the canvas where to draw contents provided from controller.
     */
    private CanvasDrawer() {}

    /**
     * Each frame calls GameViewImpl to get the collection of objects to be rendered.
     */
    public void draw() {

        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());

        gc.setLineWidth(STROKE_WIDTH);
        for (final ModelWrapper elem : GameViewImpl.getDynamicCollection()) {
            gc.setStroke(elem.getSprite());
            gc.strokeOval(
                    (elem.getX() - elem.getWidth() / 2) * scale, 
                    (elem.getY() - elem.getHeight() / 2) * scale, 
                    elem.getWidth() * scale, 
                    elem.getHeight() * scale);
        }
        for (final ModelWrapper elem : GameViewImpl.getStaticCollection()) {
            gc.setStroke(elem.getSprite());
            
            gc.strokeRect(
                    elem.getX() * scale, 
                    elem.getY() * scale, 
                    elem.getWidth() * scale, 
                    elem.getHeight() * scale);
        }
    }

    public static CanvasDrawer getSingleton() {
        if (Objects.isNull(singleton)) {
            singleton = new CanvasDrawer();
        } 
        return singleton;
    }

    public void setCanvas(final Canvas c) {
        this.canvas = c;
        this.scale = c.getWidth() / 1600;
    }
}
