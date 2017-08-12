package model;

/**
 * 
 * Represents all the entities that can be created in the game.
 *
 */
public interface Entity {

    /**
     * 
     * @return The coordinate X of the entity
     */
    double getX();

    /**
     * 
     * @return The coordinate Y of the entity
     */
    double getY();

    /**
     * 
     * @return The direction of an Entity, that is to say its inclination.
     */
    double getDirection();

    /**
     * 
     * @return The hitbox of an Entity.
     */
    Hitbox getHitbox();
}
