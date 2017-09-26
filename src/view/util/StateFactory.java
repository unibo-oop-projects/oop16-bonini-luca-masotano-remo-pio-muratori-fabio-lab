package view.util;

import view.state.GameState;
import view.state.MenuState;
import view.state.WindowState;

/**
 * Represents a factory of state objects.
 */
public interface StateFactory {

    /**
     * Creates and return a CreditsState object.
     * 
     * @return a new WindowState object
     */
    WindowState createCreditsState();

    /**
     * Creates and return a GameOverState object.
     * 
     * @return a new WindowState object
     */
    WindowState createGameOverState();

    /**
     * Creates and return a HelpState object.
     * 
     * @return a new WindowState object
     */
    WindowState createHelpState();

    /**
     * Creates and return a OptionsState object.
     * 
     * @return a new WindowState object
     */
    WindowState createOptionsState();

    /**
     * Creates and return a PauseState object.
     * 
     * @return a new WindowState object
     */
    WindowState createPauseState();

    /**
     * Creates and return a MenuState object.
     * 
     * @return a new MenuState object
     */
    MenuState createMenuState();

    /**
     * Creates and return a GameState object.
     * 
     * @return a new GameState object
     */
    GameState createGameState();

}
