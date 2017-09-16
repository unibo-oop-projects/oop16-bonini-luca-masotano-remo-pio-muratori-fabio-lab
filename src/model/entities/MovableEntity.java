package model.entities;

import java.io.Serializable;

import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;
import model.strategies.BulletMovement;
import model.strategies.MovementStrategy;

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

    public MovableEntity(HitboxCircle h, double steps, double contactDamage) {
        this.h = h;
        this.steps = steps;
        this.contactDamage = contactDamage;
    }
    
    protected abstract void performMove(final double delta);

    /**
     * Perform the movement of an object.
     * 
     */
    public void move(final double delta) {
        performMove(delta);
    }

    public double getSteps() {
        return steps;
    }

    public double getContactDamage() {
        return contactDamage;
    }

    @Override
    public HitboxCircle getHitbox() {
        return h;
    }
}
