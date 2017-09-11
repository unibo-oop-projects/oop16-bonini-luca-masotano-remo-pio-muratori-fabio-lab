package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * 
 * Represents the standard four direction.
 *
 */
public enum Direction implements Serializable {
    /**
     * The four directions.
     */
    RIGHT, LEFT, UP, DOWN;

    public static List<Direction> getRandomDirections() {
        List<Direction> values = new ArrayList<>(Arrays.asList(values()));
        Collections.shuffle(values);
        return values;
    }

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

    public static double getAngle(final Direction d) {
        switch (d) {
        case UP:
            return 0;
        case DOWN:
            return 180;
        case LEFT:
            return -90;
        default: /* case RIGHT */
            return 90;

        }
    }

}
