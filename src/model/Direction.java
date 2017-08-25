package model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * 
 * Represents the standard four direction.
 *
 */
public enum Direction {
    /**
     * The four directions.
     */
    RIGHT, LEFT, UP, DOWN;

    private static final List<Direction> VALUES = Collections.unmodifiableList(Arrays.asList(values()));
    private static final Random RANDOM = new Random();

    public static Direction getRandomDirection() {
        return VALUES.get(RANDOM.nextInt(VALUES.size()));
    }

    public static Direction getOpposite(final Direction d) {
        switch (d) {
        case UP:
            return DOWN;
        case DOWN:
            return UP;
        case LEFT:
            return RIGHT;
        default: /*case RIGHT*/
            return LEFT;

        }
    }

}
