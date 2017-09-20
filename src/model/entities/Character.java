package model.entities;

import java.util.Collection;

import model.ai.AI;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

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
    private final double knockbackDelay;
    private final AI ai;
    private double limitKnockbackDelay;

    /**
     * 
     * @param h
     *            The HitboxCircle of this entity.
     * @param ai The AI chosen for this character.
     * @param steps
     *            The number of steps performed during the movement. Represents
     *            the speed of this entity.
     * @param collisionDamage
     *            The damage made by this entity on collision with other
     *            entities.
     * @param life The health of this enemy.
     * @param knockBackDelay The time where the character is invulnerable, after that it is has been damaged.
     */
    public Character(final HitboxCircle h, final AI ai, final double steps, final double collisionDamage, final double life, final double knockBackDelay) {
        super(h, steps, collisionDamage);
        this.life = life;
        this.knockbackDelay = knockBackDelay;
        this.ai = ai;
    }

    @Override
    protected void performMove(final double delta) {
        ai.decide((int) this.getLife());
        final Hitbox x = ai.move(super.getHitbox(), super.getSteps(), delta);
        super.getHitbox().changePosition(x.getX(), x.getY());
    }

    /**
     * Create a bullet shoot by this character.
     * 
     * @param delta The delta of time.
     * @return A Collection of bullet shot
     */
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

    /**
     * Subtract the damage, given as parameter, to the life.
     * 
     * @param dmg The damage taken.
     */
    public void takeDamage(final double dmg) {
        if (this.getLimitKnockbackDelay() <= 0) {
            this.life -= dmg;
            this.resetKnockbackDelay();
        }
    }

    /**
     * Getter.
     * @return the life of this character.
     */
    public double getLife() {
        return life;
    }

    public double getKnockbackDelay() {
        return knockbackDelay;
    }
}
