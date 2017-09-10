package model.entities;

import java.io.Serializable;

import model.hitbox.Hitbox;

/**
 * 
 * Represents all the entities that can be created in the game.
 *
 */
public interface Entity<T extends Hitbox> extends Serializable {

    /**
     * @return The type of Hitbox used by this class.
     */
    T getHitbox();
}
