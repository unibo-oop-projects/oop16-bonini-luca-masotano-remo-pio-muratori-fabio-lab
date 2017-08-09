package model;

import java.util.Collection;

/**
 * 
 * Represent all the playable and enemy characters.
 *
 */
public abstract class Character extends MovableEntity {

    private ShootingType st;

    /**
     * Create a bullet shoot by this character.
     * 
     * @return The bullet shoot
     */
    public Collection<Bullet> shoot() {
        return st.shoot();
    }

    /**
     * Change the movement followed by this entity.
     * 
     * @param st
     *            The new Shooting type adopted
     */
    protected void changeShootingType(final ShootingType st) {
        this.st = st;
    }

}
