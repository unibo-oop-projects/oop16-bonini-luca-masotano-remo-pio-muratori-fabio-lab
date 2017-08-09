package model;

import java.util.Collection;

/**
 * 
 * Represents the movement executed by a playable character.
 *
 */
public interface InputMovementStrategy extends MovementStrategy {

    /**
     * 
     * Represents all possible direction that a playable character can follow
     * with the user's input.
     *
     */
    enum Direction {
        RIGHT, LEFT, UP, DOWN;
    }

    /**
     * Set the directions that a playable character have to follow.
     * 
     * @param d
     *            the directions to follow
     */
    void setDirections(Collection<Direction> d);

}
