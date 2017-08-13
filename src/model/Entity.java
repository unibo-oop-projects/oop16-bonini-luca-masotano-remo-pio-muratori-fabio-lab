package model;

/**
 * 
 * Represents all the entities that can be created in the game.
 *
 */
public interface Entity<T extends Hitbox> {

    /**
     * @return The type of Hitbox used by this class.
     */
    T getHitbox();
}
