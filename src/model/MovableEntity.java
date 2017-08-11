package model;

/**
 * 
 * Base abstract class that defines the method move for all subclasses.
 *
 */
public abstract class MovableEntity<T extends Hitbox> extends RoomEntity<T> implements Movable {

    private double steps;

    /**
     * Perform the movement of an object.
     * 
     */
    public abstract void move();

    public double getSteps() {
        return steps;
    }

    /**
     * 
     * @param steps
     *            The number of steps performed during a movement
     */
    protected void setSteps(final double steps) {
        this.steps = steps;
    }

    @Override
    public void update() {
        move();

    }

}
