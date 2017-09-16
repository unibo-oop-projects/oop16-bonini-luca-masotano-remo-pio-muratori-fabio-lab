package model.entities;

import java.util.Collection;

import model.ai.AI;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;
import model.strategies.MovementStrategy;
import model.strategies.ShootingType;

/**
 * 
 * Represent all the playable and enemy characters.
 *
 */
public abstract class Character extends MovableEntity {

    /**
     * 
     */
    private static final long serialVersionUID = 1371676753424457720L;
    private double life;
    private double knockbackDelay;
    private AI ai;
    private double limitKnockbackDelay;

    /**
     * Create a bullet shoot by this character.
     * 
     * @return A Collection of bullet shot
     */

    public Character(HitboxCircle h, AI ai, double steps, double contactDamage, double life, double knockBackDelay) {
        super(h, steps, contactDamage);
        this.life = life;
        this.knockbackDelay = knockBackDelay;
        this.ai = ai;
    }

    @Override
    protected void performMove(double delta) {
        ai.decide((int) this.getLife());
        final Hitbox x = ai.move(super.getHitbox(), super.getSteps(), delta);
        super.getHitbox().changePosition(x.getX(), x.getY());
    }

    public Collection<Bullet> shoot(final double delta) {
        ai.decide((int) this.getLife());
        return ai.shoot(super.getHitbox(), delta);
    }

    public double getLimitKnockbackDelay() {
        return limitKnockbackDelay;
    }

    protected void decrementKnockbackDelay(final double delta) {
        this.limitKnockbackDelay -= delta;
    }

    protected void resetKnockbackDelay() {
        this.limitKnockbackDelay = knockbackDelay;
    }

    public void takeDamage(double dmg) {
        if (this.getLimitKnockbackDelay() <= 0) {
            this.life -= dmg;
            this.resetKnockbackDelay();
        }
    }

    public double getLife() {
        return life;
    }

    public double getKnockbackDelay() {
        return knockbackDelay;
    }
}
