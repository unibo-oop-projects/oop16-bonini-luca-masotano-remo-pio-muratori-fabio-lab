package model.entities;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

import model.Direction;
import model.ModelVariables;
import model.hitbox.HitboxCircle;
import model.strategies.BulletMovement;
import model.strategies.MovementStrategy;
import model.strategies.ShootingType;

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
    private double rateOfFire;
    private double limitRateOfFire;

    /**
     * 
     * @param h
     *            The hitbox of this player.
     * @param steps
     *            Number of "steps" performed during a movement.
     */
    public Player(final HitboxCircle h, final MovementStrategy ms, final ShootingType st, final double steps, final double damage, final double life,
            final int rateOfFire, final int knockBackDelay) {
        super(h, ms, st, steps, damage, life, knockBackDelay);
        this.rateOfFire = rateOfFire;
        this.limitRateOfFire = 1;
    }

    @Override
    public void move(final double delta) {
        if (super.getKnockbackDelay() > 0) {
            super.decrementKnockbackDelay(delta);
        }
        super.move(delta);
    }
}
