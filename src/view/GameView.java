package view;

import java.util.List;

import controller.ModelWrapper;
import model.Map;
import view.render.CanvasDrawer;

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
     * @param savedGame
     *          true if there is a saved game to load, false otherwise
     * @param width
     *          the width of the generic room
     * @param height
     *          the height of  the generic room
     */
    void init(boolean savedGame, double width, double height);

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
     * When controller detect a romm chianging in model.
     */
    void roomChanging();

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

    /**
     * Set a CanvasDrawer variable.
     * 
     * @param drawer
     *          the object used to draw model objects on canvas.
     */
    void setDrawerReference(CanvasDrawer drawer);

    /**
     *  If a saved game is found then view must be advised.
     *
     * @param value
     *          true if there is a saved game, false otherwise.
     */
    void foundSavedGame(boolean value);

    /**
     * Return the FPS selected in the view.
     * 
     * @return
     *          the value at which the game will be rendered
     */
    int getFPSSelected();

    /**
     * Set the value of FPS selected in the option menu.
     * 
     * @param value
     *          the value selected in the ComboBox
     */
    void setFPSSelected(int value);
}
