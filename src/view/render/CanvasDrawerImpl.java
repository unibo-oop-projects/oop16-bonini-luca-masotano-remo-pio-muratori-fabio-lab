package view.render;

import java.util.List;
import java.util.Objects;

import controller.ModelWrapper;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import model.Map;

/**
 * An implementation of the interface CanvasDrawer.
 */
public final class CanvasDrawerImpl implements CanvasDrawer {

    private static final int STROKE_WIDTH = 5;

    private double scale = 2;
    private Canvas canvas;

    private static CanvasDrawerImpl singleton;

    private CanvasDrawerImpl() { }

    @Override
    public void draw(final List<ModelWrapper> staticCollection, final List<ModelWrapper> dynamicCollection, final double playerLife, final Map world) {

        final GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());

        
        
        gc.setLineWidth(STROKE_WIDTH);
        for (final ModelWrapper elem : dynamicCollection) {
            gc.setStroke(elem.getSprite());
            gc.strokeOval(
                    (elem.getX() - elem.getWidth() / 2) * scale, 
                    (elem.getY() - elem.getHeight() / 2) * scale, 
                    elem.getWidth() * scale, 
                    elem.getHeight() * scale);
        }
        for (final ModelWrapper elem : staticCollection) {
            gc.setFill(elem.getSprite());
            gc.fillRect(
                    elem.getX() * scale, 
                    elem.getY() * scale, 
                    elem.getWidth() * scale, 
                    elem.getHeight() * scale);
        }

        gc.setFill(Color.RED);
        gc.fillRect(5, 5, playerLife * 50, 18);
    }

    @Override
    public void setCanvas(final Canvas canvas) {
        this.canvas = canvas;
    } 

    @Override
    public void setScale(final double width, final double height) {
        this.scale = canvas.getWidth() / width;
    }

    /**
     * Getter of the singleton of this class.
     * @return
     *          the initialized singleton of this class
     */
    public static CanvasDrawerImpl getSingleton() {
        if (Objects.isNull(singleton)) {
            singleton = new CanvasDrawerImpl();
        } 
        return singleton;
    }
}
