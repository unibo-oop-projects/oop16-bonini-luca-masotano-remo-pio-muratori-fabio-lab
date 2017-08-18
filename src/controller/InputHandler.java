package controller;

import javafx.scene.input.KeyCode;

/**
 * Handles the user input.
 */
public interface InputHandler {

    /**
     * @param in
     *            needed to start, stop the gameloop
     */
    void viewObserver(Input in);

    /**
     * @param key
     *            to be added
     */
    void addKey(KeyCode key);

    /**
     * @param key
     *            to be removed
     */
    void removeKey(KeyCode key);

    /**
     * Removes every element of movements and shoots.
     */
    void cleanKeys();

}
