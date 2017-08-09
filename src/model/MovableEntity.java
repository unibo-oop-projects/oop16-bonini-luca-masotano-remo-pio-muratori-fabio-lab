package model;

import javafx.geometry.Point2D;

/**
 * 
 * Base abstract class that defines the method move for all subclasses.
 *
 */
public abstract class MovableEntity extends RoomEntity implements Movable {

    private MovementStrategy ms;
    private int steps;

    @Override
    public void move() {
        final Point2D p = ms.movement(super.getX(), super.getY(), super.getHitbox(), steps);
        super.getHitbox().setOrigin(p);
    }

    /**
     * Change the movement followed by this entity.
     * 
     * @param ms
     *            The new movement
     */
    protected void changeMovement(final MovementStrategy ms) {
        this.ms = ms;
    }

    /**
     * Change the number of steps made by an entity when it is moving.
     * 
     * @param steps
     *            The new movement
     */
    protected void setSteps(final int steps) {
        this.steps = steps;
    }

}
