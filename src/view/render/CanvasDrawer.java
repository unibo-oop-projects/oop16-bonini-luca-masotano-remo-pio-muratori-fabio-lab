package view.render;

import java.util.List;

import controller.ModelWrapper;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.ProgressBar;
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
     */
    void drawRoom(List<ModelWrapper> staticCollection, List<ModelWrapper> dynamicCollection, double playerLife);

    /**
     * Set the working canvas displayed in the Scene.
     * 
     * @param roomCanvas
     *          the canvas dedicated to draw the room and room contents
     * @param mapCanvas
     *          the canvas dedicated to draw the map and player room position
     * @param playerLifeBar
     *          the progress bar used to display player life
     */
    void setContents(Canvas roomCanvas, Canvas mapCanvas, ProgressBar playerLifeBar);

    /**
     * Provides the canvas the model room dimensions to scale rendered objects properly.
     * 
     * @param width
     *          the model room width
     * @param height
     *          the model room height
     */
    void setScale(double width, double height);

    /**
     * Set the game map.
     * 
     * @param world
     *          the model map
     */
    void drawMap(Map world);

}
