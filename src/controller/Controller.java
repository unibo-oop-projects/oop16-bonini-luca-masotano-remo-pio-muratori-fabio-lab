package controller;

import view.GameView;

/**
 * Starts GameController and returns it. Also handles game saves.
 */
public interface Controller {

    /**
     * Handles the saves.
     */
    void save();

    /**
     * Resumes the game loop.
     */
    void resumeGameLoop();

    /**
     * Pauses the loop.
     */
    void stopGameLoop();

    /**
     * Starts a new game.
     */
    void newGame();

    /**
     * Closes the application.
     */
    void exit();

    /**
     * Starts gameView.
     */
    void initView();

    /**
     * @return the gameView
     */
    GameView getGameView();

}
