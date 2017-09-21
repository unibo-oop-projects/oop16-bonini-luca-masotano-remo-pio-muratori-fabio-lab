package model.entities;

import model.ai.AI;
import model.hitbox.HitboxCircle;

/**
 * 
 * Represents the player.
 *
 */
public class Player extends Character {

    /**
     * 
     */
    private static final long serialVersionUID = 1228468980197930438L;

    /**
     * The constructor of the class Enemy.
     * 
     * @param h
     *            The HitboxCircle of this entity. Movable entities have only
     *            HitboxCircle.
     * @param steps
     *            The number of steps performed during the movement. Represents
     *            the speed of this entity.
     * @param collisionDamage
     *            The damage made by this entity on collision with other
     *            entities.
     * @param life
     *            The health of this enemy.
     * @param ai
     *            The AI chosen for this enemy.
     */
    public Player(final HitboxCircle h, final AI ai, final double steps, final double collisionDamage,
            final double life, final double knockBackDelay, final double fireRate, final double bulletDamage,
            final double bulletRange, final double bulletSteps) {
        super(h, ai, steps, collisionDamage, life, knockBackDelay, fireRate, bulletDamage, bulletRange, bulletSteps);
    }

    @Override
    public void move(final double delta) {
        if (super.getKnockbackDelay() > 0) {
            super.decrementKnockbackDelay(delta);
        }
        super.move(delta);
    }
}
