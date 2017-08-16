package controller;

import java.util.Set;

import javafx.scene.input.KeyCode;

/**
 * Handles the user input.
 */
public interface InputHandler {

    /**
     * @param string
     *            needed to start, stop the gameloop
     */
    void viewObserver(String string);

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

}
