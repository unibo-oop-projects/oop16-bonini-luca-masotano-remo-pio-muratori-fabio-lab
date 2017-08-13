package model;

import java.util.Collection;

/**
 * 
 * Represent all the playable and enemy characters.
 *
 */
public abstract class Character extends MovableEntity {

    private double life;
    private double damage;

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
    
    public double getLife(){
        return life;
    }
    
    public double getDamage(){
        return damage;
    }

    protected void setDamage(final double damage) {
        this.damage = damage;
    }

    protected void setLife(final double life) {
        this.life = life;
    }
}
