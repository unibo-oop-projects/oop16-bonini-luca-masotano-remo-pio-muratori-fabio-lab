package model.utils;

import java.util.Collection;
import java.util.List;

import model.Direction;
import model.entities.Enemy;
import model.hitbox.HitboxCircle;

/**
 * 
 * An utility class to handle all the variables needed by the classes of the
 * model.
 *
 */
public final class ModelVariables {

    private static HitboxCircle p;
    private static Collection<Direction> moveInput;
    private static Collection<Direction> shootInput;
    private static Collection<Enemy> enemies;

    private ModelVariables() {

    }

    /**
     * Set all the internal variable to refer to the parameters.
     * 
     * @param player
     *            The position of the entity player.
     * @param playerMove
     *            The possible directions for the player.
     * @param playerShoot
     *            The directions where the player can shoot.
     * @param enemies
     *            The collection of enemies.
     */
    public static void setAll(final HitboxCircle player, final List<Direction> playerMove,
            final List<Direction> playerShoot, final Collection<Enemy> enemies) {
        setInputs(playerMove, playerShoot);
        setPlayerHitbox(player);
        setEnemies(enemies);
    }

    /**
     * Set the playerMove and playerShoot to refer to parameters.
     * @param playerMove
     *            The possible directions for the player.
     * @param playerShoot
     *            The directions where the player can shoot.
     */
    public static void setInputs(final Collection<Direction> playerMove, final Collection<Direction> playerShoot) {
        moveInput = playerMove;
        shootInput = playerShoot;
    }

    /**
     * Set the player hitbox.
     * @param player
     *            The position of the entity player.
     */
    public static void setPlayerHitbox(final HitboxCircle player) {
        p = player;
    }

    /**
     * 
     * @return A collection of possible move direction of the player.
     */
    public static Collection<Direction> getMoveDirection() {
        return moveInput;
    }

    /**
     * 
     * @return A collection of possible shoot direction of the player.
     */
    public static Collection<Direction> getShootDirection() {
        return shootInput;
    }

    /**
     * 
     * @return The position of the player.
     */
    public static HitboxCircle getPlayerPosition() {
        return p;
    }

    /**
     * Getter for the enemies.
     * 
     * @return A collection of enemies.
     */
    public static Collection<Enemy> getEnemies() {
        return enemies;
    }

    /**
     * Setter for the collection of enemies.
     * 
     * @param enemies The collection of enemies.
     */
    public static void setEnemies(final Collection<Enemy> enemies) {
        ModelVariables.enemies = enemies;
    }
}
