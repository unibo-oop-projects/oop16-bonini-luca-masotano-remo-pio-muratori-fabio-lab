package view;

import java.util.Set;

import controller.InputHandler;
import controller.ModelWrapper;
import model.Map;

/**
 * Manage the game view providing methods used by the controller.
 */
public interface GameView {

    /**
     * Set the list of objects modified each frame.
     *
     * @param collection 
     *          the Set of model objects adapted to be displayed
     */
    void setDynamicCollection(Set<ModelWrapper> collection);

    /**
     * Set the list of objects modified during specific times of the game.
     *
     * @param collection 
     *          the Set of model objects adapted to be displayed
     */
    void setStaticCollection(Set<ModelWrapper> collection);

    /**
     * Initialize the view.
     * 
     * @param observer
     *          the view to controller communication is managed by this object
     */
    void init(InputHandler observer);

    /**
     * Provides room width and height; needed by view to render entities proportionally.
     * 
     * @param width
     *          the width of the generic room
     * @param height
     *          the height of  the generic room
     */
    void setModelSizes(double width, double height); 

    /**
     * Provides to the view the numeric value of player life; required to display correctly player life in game.
     * 
     * @param life
     *          the player life
     */
    void setPlayerLife(double life);
    
    /**
     * Provides to the view the entire map; required to display a map in game.
     * 
     * @param currentRoom
     *          specify the current room in which the player is
     * @param world
     *          an object containing all the rooms of this floor
     */
    void setMap(int currentRoom, Map world);
}
