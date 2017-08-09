package model;

import java.util.Collection;
import java.util.HashSet;

import javafx.geometry.Point2D;

/**
 * 
 * Represents the movement executed by a playable character.
 *
 */
public class InputMovement implements InputMovementStrategy {

    private Collection<Direction> d;

    /**
     * The Constructor.
     */
    public InputMovement() {
        d = new HashSet<Direction>();
    }

    @Override
    public Point2D movement(final int x, final int y, final Hitbox h, final int steps) {
        if (d.contains(Direction.RIGHT)) {
            return new Point2D(x + steps, y);
        }
        if (d.contains(Direction.LEFT)) {
            return new Point2D(x - steps, y);
        }
        if (d.contains(Direction.UP)) {
            return new Point2D(x, y + steps);
        }
        if (d.contains(Direction.DOWN)) {
            return new Point2D(x, y - steps);
        }
        return new Point2D(x, y);
    }

    @Override
    public void setDirections(final Collection<Direction> d) {
        this.d = d;
    }

}
