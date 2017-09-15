package model.entities;

import model.hitbox.HitboxCircle;

/**
 * 
 * The common interface that represents all the movable entities.
 *
 */
public interface Movable extends Entity<HitboxCircle> {

    public double getSteps();

    public double getContactDamage();

    public void move(final double delta);

}
