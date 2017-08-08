package controller;

/**
 * Handles the user input.
 */
public interface InputHandler {

    /**
     * Preset of input keys used in the game.
     */
    enum Keys {
        UP, DOWN, RIGHT, LEFT, SPACE
    }

    /**
     * 
     */
    void viewObserver();

}
