package model;

import java.util.Collection;

/**
 * 
 * Represent all the playable and enemy characters.
 *
 */
public abstract class Character extends MovableEntity {

    private double life;
    private int rateOfFire;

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

    public void takeDamage(double dmg) {
        setLife(getLife() - dmg);
    }

    public double getLife() {
        return life;
    }

    public int getRateOfFire() {
        return rateOfFire;
    }

    protected void setLife(final double life) {
        this.life = life;
    }

    protected void setRateOfFire(int rateOfFire) {
        this.rateOfFire = rateOfFire;
    }
}
