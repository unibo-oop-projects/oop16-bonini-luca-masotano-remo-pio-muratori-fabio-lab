package model.strategies;

import java.io.Serializable;

import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

/**
 * 
 * The logic of Movement. This interface represents a path or movement followed
 * by movable entities.
 *
 */
public interface MovementStrategy extends Serializable {

    /**
     *
     * @param h
     *            the coordinate Hitbox of the entity to be moved
     * @param steps
     *            The steps covered by an entity type
     */
    Hitbox movement(HitboxCircle h, double steps, double delta);
}
