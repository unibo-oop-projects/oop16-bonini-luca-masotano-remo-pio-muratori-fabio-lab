package view;

import java.util.List;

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
     *          the List of model objects adapted to be displayed
     */
    void setDynamicCollection(List<ModelWrapper> collection);

    /**
     * Set the list of objects modified during specific times of the game.
     *
     * @param collection 
     *          the List of model objects adapted to be displayed
     */
    void setStaticCollection(List<ModelWrapper> collection);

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
     * @param world
     *          an object containing all the rooms of this floor
     */
    void setMap(Map world);

    /**
     * Whenever the game end, view must change scene.
     * 
     * @param victory
     *          based on this boolean, the state manager can show different senes.
     */
    void gameOver(boolean victory);

    /**
     * Whenever the game start, view must change scene.
     */
    void gameStarted();
    
    /**
     * When controller detect a romm chianging in model.
     */
    void roomChanging();
    
    /**
     * When controller detect a romm chianging in model.
     */
    void gameResumed();

    /**
     * Periodically send the current fps value to be displayed somehow.
     * 
     * @param value
     *          the frames per second at which the game loop is working
     */
    void setFPS(int value);

    /**
     * Provides a MainGUI variable.
     * 
     * @param mainGUI
     *          the javaFX Application initialized
     */
    void setGUIReference(MainGUI mainGUI);
}
