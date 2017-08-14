package model;

import javafx.geometry.Point2D;

/**
 * 
 * The logic of Movement. This interface represents a path or movement 
 * followed by movable entities.
 *
 */
public interface MovementStrategy {

    /**
     *
     * @param h the coordinate Hitbox of the entity to be moved
     * @param steps The steps covered by an entity type
     */
    Hitbox movement(Hitbox h, double steps, double angle);
}
