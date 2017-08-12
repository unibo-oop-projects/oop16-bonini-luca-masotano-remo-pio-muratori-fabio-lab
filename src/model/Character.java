package model;

import java.util.Collection;

/**
 * 
 * Represent all the playable and enemy characters.
 *
 */
public abstract class Character<T extends HitboxCircle> extends MovableEntity<T> {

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

}
