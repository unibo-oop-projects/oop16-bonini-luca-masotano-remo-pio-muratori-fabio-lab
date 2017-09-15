package model.entities;

import model.hitbox.HitboxCircle;
import model.strategies.MovementStrategy;
import model.strategies.ShootingType;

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

    public Enemy(final HitboxCircle h, final double steps, final double contactDamage, final double life,
            final ShootingType st, final MovementStrategy ms) {
        super(h, ms, st, steps, contactDamage, life, 0);
    }

}
