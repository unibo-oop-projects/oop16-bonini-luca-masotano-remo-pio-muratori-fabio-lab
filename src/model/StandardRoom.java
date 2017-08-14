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
    private final List<HitboxRectangle> doors;
    private final List<HitboxRectangle> walls;

    private StandardRoom() {
        doors = new ArrayList<HitboxRectangle>();
        walls = new ArrayList<HitboxRectangle>();

        /* North Door */
        doors.add(new HitboxRectangle(WIDTH / 2 - DOOR_WIDTH / 2, HEIGHT - DOOR_HEIGHT, DOOR_WIDTH, DOOR_HEIGHT));
        /* South Door */
        doors.add(new HitboxRectangle(WIDTH / 2 - DOOR_WIDTH / 2, 0, DOOR_WIDTH, DOOR_HEIGHT));
        /* West Door */
        doors.add(new HitboxRectangle(0, HEIGHT / 2 - DOOR_WIDTH / 2, DOOR_HEIGHT, DOOR_WIDTH));
        /* East Door */
        doors.add(new HitboxRectangle(WIDTH - DOOR_HEIGHT, HEIGHT / 2 - DOOR_WIDTH / 2, DOOR_HEIGHT, DOOR_WIDTH));

        /* North Wall */
        walls.add(new HitboxRectangle(0, HEIGHT - WALL_THICKNESS, WIDTH, WALL_THICKNESS));
        /* South Wall */
        walls.add(new HitboxRectangle(0, 0, WIDTH, WALL_THICKNESS));
        /* West Wall */
        walls.add(new HitboxRectangle(0, 0, WALL_THICKNESS, HEIGHT));
        /* East Wall */
        walls.add(new HitboxRectangle(WIDTH - WALL_THICKNESS, 0, WALL_THICKNESS, HEIGHT));
    }

    /**
     * 
     * @return An instance of this class.
     */
    public static StandardRoom getStandardRoom() {
        return SR;
    }

    public static double getWidth() {
        return WIDTH;
    }

    public static double getHeight() {
        return HEIGHT;
    }

    public static HitboxRectangle getRoomSpace() {
        return new HitboxRectangle(WALL_THICKNESS, WALL_THICKNESS, WIDTH - WALL_THICKNESS, HEIGHT - WALL_THICKNESS);
    }

    public HitboxRectangle getDoor(CardinalDirection d) {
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

    public List<HitboxRectangle> getWalls() {
        return Collections.unmodifiableCollection(walls).stream().collect(Collectors.toList());
    }

    enum CardinalDirection {
        NORTH, SOUTH, EAST, WEST
    }
}
