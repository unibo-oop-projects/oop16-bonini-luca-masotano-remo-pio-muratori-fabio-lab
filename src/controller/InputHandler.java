package controller;

import javafx.scene.input.KeyCode;

/**
 * Handles the user input.
 */
public interface InputHandler {

    /**
     * @param k
     *            Key pressed
     */
    void viewObserver(KeyCode k);

    /**
     * @param string
     *            needed to start, stop the gameloop
     */
    void viewObserver(String string);

}
