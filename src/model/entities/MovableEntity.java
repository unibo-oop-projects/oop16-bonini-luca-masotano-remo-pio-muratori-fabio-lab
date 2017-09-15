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
    private final MovementStrategy ms;

    public MovableEntity(HitboxCircle h, MovementStrategy ms, double steps, double contactDamage) {
        this.ms = ms;
        this.h = h;
        this.steps = steps;
        this.contactDamage = contactDamage;
    }

    /**
     * Perform the movement of an object.
     * 
     */
    public void move(final double delta) {
        final Hitbox x = ms.movement(h, this.steps, delta);
        this.h.changePosition(x.getX(), x.getY());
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
