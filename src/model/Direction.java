package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 
 * Represents the standard four direction.
 *
 */
public enum Direction implements Serializable {
    /**
     * The four directions.
     */
    RIGHT(90), LEFT(-90), UP(0), DOWN(180);

    private final double angle;

    Direction(final double angle) {
        this.angle = angle;
    }

    /**
     * 
     * @return A List of four random directions.
     */
    public static List<Direction> getRandomDirections() {
        final List<Direction> values = new ArrayList<>(Arrays.asList(values()));
        Collections.shuffle(values);
        return values;
    }

    /**
     * 
     * @param d
     *            The direction.
     * @return The opposite direction.
     */
    public static Direction getOpposite(final Direction d) {
        switch (d) {
        case UP:
            return DOWN;
        case DOWN:
            return UP;
        case LEFT:
            return RIGHT;
        default: /* case RIGHT */
            return LEFT;

        }
    }

    /**
     * 
     * @return The angle associated with this direction,
     */
    public double getAngle() {
        return this.angle;
    }

}
