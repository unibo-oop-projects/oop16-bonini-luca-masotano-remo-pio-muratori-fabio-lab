package model;

/**
 * 
 * The common interface that represents all the movable entities.
 *
 */
public interface Movable extends Entity {

    /**
     * Perform the movement, and thus the change of coordinates, of an entity.
     */
    void move();

}
