package model.entities;

import model.ai.AI;
import model.hitbox.HitboxCircle;

/**
 * 
 * Represents all the types of enemy.
 *
 */
public class Enemy extends Character {

    /**
     * 
     */
    private static final long serialVersionUID = 7584451913576603917L;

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
    public Enemy(final HitboxCircle h, final AI ai, final double steps, final double collisionDamage, final double life,
            final double knockBackDelay, final double fireRate, final double bulletDamage, final double bulletRange,
            final double bulletSteps) {
        super(h, ai, steps, collisionDamage, life, 0, fireRate, bulletDamage, bulletRange, bulletSteps);
    }

    @Override
    public void pickUpItem(final Item item) {

    }

}
