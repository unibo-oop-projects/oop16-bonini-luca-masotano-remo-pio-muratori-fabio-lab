package controller;

/**
 * Handles the game.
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
}
