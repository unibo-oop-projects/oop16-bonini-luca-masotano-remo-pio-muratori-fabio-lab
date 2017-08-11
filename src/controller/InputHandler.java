package controller;

import java.util.Set;

import javafx.scene.input.KeyCode;

/**
 * Handles the user input.
 */
public interface InputHandler {

    /**
     * @param k
     *            Key pressed
     */
    void viewObserver(Set<KeyCode> k);

    /**
     * @param string
     *            needed to start, stop the gameloop
     */
    void viewObserver(String string);

}
