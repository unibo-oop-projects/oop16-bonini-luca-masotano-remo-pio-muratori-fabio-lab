package model;

import java.util.Collection;

import model.entities.Bullet;
import model.entities.Player;
import model.map.Map;

/**
 * 
 * Represents the main class of the model.
 *
 */
public interface GameModel {

    /**
     * 
     * @param pmove
     *            Represents the direction where the player have to move.
     * @param playerShoot
     *            Represents the direction where the player have to shoot.
     * @param delta
     *            The delta of time.
     */
    void update(Collection<Direction> pmove, Collection<Direction> playerShoot, double delta);

    /**
     * 
     * @return The instance of the player.
     */
    Player getPlayer();

    /**
     * 
     * @return A collection of bullets out of their range.
     */
    Collection<Bullet> getDeadBullets();

    /**
     * Clear all the bullets shot by entities.
     */
    void clearBullets();

    /**
     * 
     * @return The collection of bullets shot by the player.
     */
    Collection<Bullet> getPlayerBullets();

    /**
     * 
     * @return The collection of bullets shot by enemies.
     */
    Collection<Bullet> getEnemiesBullets();

    /**
     * 
     * @return The map of the game.
     */
    Map getMap();

    /**
     * 
     * @return True if the player has changed room, false otherwise.
     */
    boolean roomChanged();

    /**
     * 
     * @return True if the game is over, false otherwise.
     */
    boolean isGameOver();

}