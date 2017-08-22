package view.render;

import java.util.List;

import controller.ModelWrapper;
import javafx.scene.canvas.Canvas;
import model.Map;

/**
 * 
 */
public interface CanvasDrawer {

    /**
     * Send to CanvasDrawer all the necessary to display the game.
     * 
     * @param staticCollection
     *          the first collection which objects must be rendered
     * @param dynamicCollection
     *          the second collection which objects must be rendered
     * @param playerLife
     *          the current player life to be displayer
     * @param worldMap
     *          the full map containing rooms
     */
    void draw(List<ModelWrapper> staticCollection, List<ModelWrapper> dynamicCollection, double playerLife, Map worldMap);

    /**
     * Set the working canvas displayed in the Scene.
     * 
     * @param canvas
     *          the canvas used by the scene that needs to be modified each game loop
     */
    void setCanvas(Canvas canvas);

    /**
     * Provides the canvas the model room dimensions to scale rendered objects properly.
     * 
     * @param width
     *          the model room width
     * @param height
     *          the model room height
     */
    void setScale(double width, double height);

}
