package model;

import java.io.Serializable;

/**
 * 
 * Base abstract class that defines the method move for all subclasses.
 *
 */
public abstract class MovableEntity implements Movable {

    /**
     * 
     */
    private static final long serialVersionUID = -1731480086869764267L;
    private double steps;
    private HitboxCircle h;
    private double contactDamage;

    /**
     * Perform the movement of an object.
     * 
     */
    public abstract void move();

    @Override
    public void update() {
        move();

    }

    public double getSteps() {
        return steps;
    }

    @Override
    public HitboxCircle getHitbox() {
        return h;
    }

    protected void setHitbox(final HitboxCircle h) {
        this.h = h;
    }

    /**
     * 
     * @param steps
     *            The number of steps performed during a movement
     */
    protected void setSteps(final double steps) {
        this.steps = steps;
    }

    public double getContactDamage() {
        return contactDamage;
    }

    protected void setContactDamage(double contactDamage) {
        this.contactDamage = contactDamage;
    }
}
