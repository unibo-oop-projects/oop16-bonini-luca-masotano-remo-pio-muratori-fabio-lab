package model.utils;

import java.util.Collection;
import java.util.List;

import model.Direction;
import model.hitbox.Hitbox;

/**
 * 
 * An utility class to handle all the variables needed by the classes of the model.
 *
 */
public final class ModelVariables {

    private static Hitbox p;
    private static Collection<Direction> moveInput;
    private static Collection<Direction> shootInput;

    private ModelVariables() {

    }

    /**
     * 
     * @param player
     *            The position of the entity player.
     * @param playerMove
     *            The possible directions for the player.
     * @param playerShoot
     *            The directions where the player can shoot.
     */
    public static void updateAll(final Hitbox player, final List<Direction> playerMove, final List<Direction> playerShoot) {
        updateInputs(playerMove, playerShoot);
        updatePlayerPosition(player);
    }

    /**
     * 
     * @param playerMove The possible directions for the player.
     * @param playerShoot The directions where the player can shoot.
     */
    public static void updateInputs(final Collection<Direction> playerMove, final Collection<Direction> playerShoot) {
        moveInput = playerMove;
        shootInput = playerShoot;
    }

    /**
     * 
     * @param player The position of the entity player.
     */
    public static void updatePlayerPosition(final Hitbox player) {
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
    public static Hitbox getPlayerPosition() {
        return p;
    }
}
