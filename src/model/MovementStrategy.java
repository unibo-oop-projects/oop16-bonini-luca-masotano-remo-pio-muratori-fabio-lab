package model;

/**
 * 
 * The logic of Movement. This interface represents a path or movement 
 * followed by movable entities.
 *
 */
public interface MovementStrategy {

    /**
     * 
     * @param x the coordinate x of the entity to be moved
     * @param y the coordinate y of the entity to be moved
     * @param h the coordinate Hitbox of the entity to be moved
     */
    void movement(int x, int y, Hitbox h);
}
