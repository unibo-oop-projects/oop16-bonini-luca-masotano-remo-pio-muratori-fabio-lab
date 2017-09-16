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

    public Enemy(final HitboxCircle h, final double steps, final double contactDamage, final double life, final AI ai) {
        super(h, ai, steps, contactDamage, life, 0);
    }

}
