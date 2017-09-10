package model.strategies;

import java.io.Serializable;
import java.util.Collection;

import model.entities.Bullet;
import model.hitbox.Hitbox;

/**
 * 
 * Represents all the type of shoot created in the game.
 *
 */
public interface ShootingType extends Serializable {

    /**
     * Implements the algorithm which determines how many bullet are shot and their type.
     * @return The bullet shot
     */
    Collection<Bullet> shoot(final Hitbox from, final double delta);

}
