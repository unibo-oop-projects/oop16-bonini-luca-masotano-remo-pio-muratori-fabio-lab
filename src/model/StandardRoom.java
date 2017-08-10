package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public final class StandardRoom {

    private static final double WIDTH = 1600;
    private static final double HEIGHT = 900;
    private static final double WALL_THICKNESS = 10;
    private static final double DOOR_HEIGHT = 10;
    private static final double DOOR_WIDTH = 200;
    private static final StandardRoom SR = new StandardRoom();
    private final List<Hitbox> doors;
    private final List<Hitbox> walls;

    private StandardRoom() {
        doors = new ArrayList<Hitbox>();
        walls = new ArrayList<Hitbox>();

        /* North Door */
        doors.add(HitboxStaticFactory.getRectangularHitbox(WIDTH / 2 - DOOR_WIDTH / 2, HEIGHT - DOOR_HEIGHT, DOOR_WIDTH,
                DOOR_HEIGHT));
        /* South Door */
        doors.add(HitboxStaticFactory.getRectangularHitbox(WIDTH / 2 - DOOR_WIDTH / 2, 0, DOOR_WIDTH, DOOR_HEIGHT));
        /* West Door */
        doors.add(HitboxStaticFactory.getRectangularHitbox(0, HEIGHT / 2 - DOOR_WIDTH / 2, DOOR_HEIGHT, DOOR_WIDTH));
        /* East Door */
        doors.add(HitboxStaticFactory.getRectangularHitbox(WIDTH - DOOR_HEIGHT, HEIGHT / 2 - DOOR_WIDTH / 2,
                DOOR_HEIGHT, DOOR_WIDTH));

        /* North Wall */
        walls.add(HitboxStaticFactory.getRectangularHitbox(0, HEIGHT - WALL_THICKNESS, WIDTH, WALL_THICKNESS));
        /* South Wall */
        walls.add(HitboxStaticFactory.getRectangularHitbox(0, 0, WIDTH, WALL_THICKNESS));
        /* West Wall */
        walls.add(HitboxStaticFactory.getRectangularHitbox(0, 0, WALL_THICKNESS, HEIGHT));
        /* East Wall */
        walls.add(HitboxStaticFactory.getRectangularHitbox(WIDTH - WALL_THICKNESS, 0, WALL_THICKNESS, HEIGHT));
    }

    /**
     * 
     * @return An instance of this class.
     */
    public static StandardRoom getStandardRoom() {
        return SR;
    }

    public Hitbox getDoor(CardinalDirection d) {
        switch (d) {
        case NORTH:
            return doors.get(0);
        case SOUTH:
            return doors.get(1);
        case WEST:
            return doors.get(2);
        case EAST:
            return doors.get(3);
        }

        throw new IllegalArgumentException();
    }

    public List<Hitbox> getWalls() {
        return Collections.unmodifiableCollection(walls).stream().collect(Collectors.toList());
    }

    enum CardinalDirection {
        NORTH, SOUTH, EAST, WEST
    }
}
