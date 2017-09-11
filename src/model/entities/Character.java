package model.entities;

import java.util.Collection;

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
    private double limitKnockbackDelay;

    /**
     * Create a bullet shoot by this character.
     * 
     * @return A Collection of bullet shot
     */
    public abstract Collection<Bullet> shoot(final double delta);

    @Override
    public void update(final double delta) {
        super.update(delta);
        shoot(delta);

        /*
         * if (this.limitKnockbackDelay <= 0) { this.resetKnockbackDelay(); }
         * else { this.decrementKnockbackDelay(delta); }
         */
    }

    protected void setKnockbackDelay(final int delay) {
        this.knockbackDelay = delay;
        this.resetKnockbackDelay();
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
            this.setLife(getLife() - dmg);
            this.resetKnockbackDelay();
        }
    }

    public double getLife() {
        return life;
    }

    public double getKnockbackDelay() {
        return knockbackDelay;
    }

    protected void setLife(final double life) {
        this.life = life;
    }
}
