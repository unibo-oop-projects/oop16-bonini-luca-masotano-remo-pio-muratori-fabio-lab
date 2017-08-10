package controller;

/**
 * Handles the GameLoop and the game's saves.
 */
public interface GameController {

    /**
     * Handles the saves.
     */
    void save();

    /**
     * Starts the game loop.
     */
    void start();

    /**
     * Pauses the loop.
     */
    void stop();

    /**
     * 
     * @return true if the gameloop is running.
     */
    boolean isRunning();

    /**
     * Sets the game controller (run or pause).
     * 
     * @param set
     *            value true: run, false: pause
     */
    void setRunning(boolean set);
}
