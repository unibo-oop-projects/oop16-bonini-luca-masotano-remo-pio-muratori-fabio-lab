package model;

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
    private int rateOfFire;
    private int knockbackDelay;

    /**
     * Create a bullet shoot by this character.
     * 
     * @return A Collection of bullet shot
     */
    public abstract Collection<Bullet> shoot();

    @Override
    public void update() {
        super.update();
        shoot();
    }

    public void setKnockbackDelay(int delay, int angle) {
        this.knockbackDelay = delay;
    }

    public void takeDamage(double dmg) {
        setLife(getLife() - dmg);
    }

    public double getLife() {
        return life;
    }

    public int getRateOfFire() {
        return rateOfFire;
    }

    public int getKnockbackDelay() {
        return knockbackDelay;
    }

    protected void setLife(final double life) {
        this.life = life;
    }

    protected void setRateOfFire(int rateOfFire) {
        this.rateOfFire = rateOfFire;
    }
}
