package controller;

import java.util.Set;

import javafx.scene.input.KeyCode;
import model.Direction;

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

    /**
     * @return a collection of stored movement inputs
     */
    Set<Direction> getMovements();

    /**
     * @return a collection of stored shoot inputs
     */
    Set<Direction> getShoots();

}
