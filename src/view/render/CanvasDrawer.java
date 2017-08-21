package view.render;

import java.util.Set;

import controller.ModelWrapper;
import javafx.scene.canvas.Canvas;

/**
 * 
 */
public interface CanvasDrawer {

    /**
     * Each frame calls GameViewImpl to get the collection of objects to be rendered.
     * 
     * @param staticCollection
     *          the first collection which objects must be rendered
     *
     * @param dynamicCollection
     *          the second collection which objects must be rendered
     */
    void draw(Set<ModelWrapper> staticCollection, Set<ModelWrapper> dynamicCollection);

    /**
     * Set the working canvas displayed in the Scene.
     * @param canvas
     *          the canvas used by the scene and needs to be modified each game loop
     */
    void setCanvas(Canvas canvas);
}
