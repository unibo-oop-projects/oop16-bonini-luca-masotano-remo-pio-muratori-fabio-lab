package controller;

/**
 * Handles the user input.
 */
public interface InputHandler {

    /**
     * Preset of input keys used in the game.
     */
    enum Keys {
        W, A, S, D, UP, DOWN, RIGHT, LEFT, SPACE, ESC
    }

    /**
     * 
     */
    void viewObserver();

}
