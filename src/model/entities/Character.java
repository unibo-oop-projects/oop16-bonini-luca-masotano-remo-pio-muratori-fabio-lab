package model.entities;

/**
 * 
 * Represent all the playable and enemy characters.
 *
 */
public interface Character extends Movable {

    /**
     * 
     * @return The radius of the HitboxCircle of the enemy.
     */
    double getRadius();

    /**
     * 
     * @return The number of steps performed during the movement. Represents the
     *         speed of this entity.
     */
    double getSteps();

    /**
     * 
     * @return The damage made by this entity on collision with other entities.
     */
    double getDamage();

    /**
     * 
     * @return The health of this enemy.
     */
    double getLife();

    /**
     * 
     * @return The fire rate of this enemy.
     */
    double getFireRate();

    /**
     * 
     * @return The knockback delay of this enemy.
     */
    double getKnockbackDelay();

}