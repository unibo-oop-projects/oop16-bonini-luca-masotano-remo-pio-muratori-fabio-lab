package controller;

/**
 * Handles the GameLoop and the game's saves.
 */
public interface GameController {
    /**
     * Updates game model.
     */
    void gameLoop();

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
}
