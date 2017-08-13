package model;

/**
 * 
 * Represents all the entities that can be created in the game.
 *
 */
public interface Entity {

    /**
     * @param <T> The type returned. it can be everything that extends Hitbox.
     * @return The type of Hitbox used by this class.
     */
    <T extends Hitbox> T getHitbox();
}
