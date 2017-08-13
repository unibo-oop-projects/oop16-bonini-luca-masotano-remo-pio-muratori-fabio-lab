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
     * @return the gameloop
     */
    GameLoop getGameLoop();

    /**
     * Starts the game loop.
     */
    void startGameLoop();

    /**
     * Pauses the loop.
     */
    void stopGameLoop();

    /**
     * Starts gameView.
     */
    void initView();

    /**
     * @return the gameView
     */
    GameView getGameView();

}
