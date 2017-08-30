package controller;

import java.util.Set;

import model.Direction;
import model.GameModel;
import view.GameView;

/**
 * Starts GameController and returns it. Also handles game saves.
 */
public interface Controller {

    /**
     * Handles the saves.
     * 
     * @param gm
     *            GameModel
     */
    void save(GameModel gm);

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
     * Loads a previous game.
     */
    void loadGame();

    /**
     * Starts gameView.
     */
    void initView();

    /**
     * @return the gameView
     */
    GameView getGameView();

    /**
     * @return a set of player's movement directions
     */
    Set<Direction> getObserverMovements();

    /**
     * @return a direction where the bullet will go or an optional.empty
     */
    Set<Direction> getObserverShoot();

    /**
     * Tells the view the game is over.
     */
    void gameOver();

    /**
     * @param d
     *            input movement key
     */
    void addMovements(Direction d);

    /**
     * @param d
     *            input shoot key
     */
    void addShoots(Direction d);

    /**
     * @param d
     *            input movement key
     */
    void removeMovements(Direction d);

    /**
     * @param d
     *            input shoot key
     */
    void removeShoots(Direction d);

    /**
     * @return true if exists a saved game
     */
    boolean isASavedGame();

}
