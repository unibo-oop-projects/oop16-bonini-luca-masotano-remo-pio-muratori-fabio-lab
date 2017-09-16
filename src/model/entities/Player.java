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
     * 
     * @param h
     *            The hitbox of this player.
     * @param steps
     *            Number of "steps" performed during a movement.
     */
    public Player(final HitboxCircle h, final AI ai, final double steps, final double damage, final double life,
            final int rateOfFire, final int knockBackDelay) {
        super(h, ai, steps, damage, life, knockBackDelay);
    }

    @Override
    public void move(final double delta) {
        if (super.getKnockbackDelay() > 0) {
            super.decrementKnockbackDelay(delta);
        }
        super.move(delta);
    }
}
