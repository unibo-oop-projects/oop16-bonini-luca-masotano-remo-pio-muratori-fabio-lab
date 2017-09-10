package model;

/**
 * 
 * The common interface that represents all the movable entities.
 *
 */
public interface Movable extends Entity<HitboxCircle> {

    public double getSteps();

    /**
     * Perform operations to update an entity.
     */
    void update(final double delta);

}
