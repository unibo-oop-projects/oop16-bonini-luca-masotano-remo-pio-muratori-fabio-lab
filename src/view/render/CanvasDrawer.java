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
     * Draw on canvas model contents.
     */
    void draw();

    /**
     * Set the working canvas displayed in the Scene.
     * 
     * @param roomCanvas
     *          the canvas dedicated to draw the room and room contents
     * @param mapCanvas
     *          the canvas dedicated to draw the map and player room position
     */
    void setGraphicsContext(Canvas roomCanvas, Canvas mapCanvas);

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
     * Setter of the variable staticCollections; here are contained all the "unmovable" objects of a room like doors and walls.
     * 
     * @param collection
     *          a collection of ModelWrapper objects
     */
    void setStaticCollection(List<ModelWrapper> collection);

    /**
     * Setter of the variable dynamicCollections; here are contained all the movable objects of a room like player, enemies and bullets.
     * 
     * @param collection
     *          a collection of ModelWrapper objects
     */
    void setDynamicCollection(List<ModelWrapper> collection);

    /**
     * Setter of the model.Map variable needed to render the game map.
     * 
     * @param world
     *          the model map variable
     */
    void setMap(Map world);

    /**
     * Setter of the player life variable.
     * 
     * @param life
     *          the model player life
     */
    void setPlayerLife(double life);

}
