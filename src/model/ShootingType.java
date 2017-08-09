package model;

import java.util.Collection;

/**
 * 
 * Represents all the type of shoot created in the game.
 *
 */
public interface ShootingType {

    /**
     * Implements the algorithm which determines how many bullet are shot and their type.
     * @return The bullet shot
     */
    Collection<Bullet> shoot();

}
