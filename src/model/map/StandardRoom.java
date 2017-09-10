package model.map;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import model.Direction;
import model.hitbox.Hitbox;
import model.hitbox.HitboxRectangle;

public final class StandardRoom {

    private static final double WIDTH = 1600;
    private static final double HEIGHT = 900;
    private static final double WALL_THICKNESS = 50;
    private static final double DOOR_HEIGHT = 50;
    private static final double DOOR_WIDTH = 200;
    private static final List<HitboxRectangle> DOORS = new ArrayList<HitboxRectangle>();
    private static final StandardRoom SR = new StandardRoom();
    private static List<HitboxRectangle> walls;

    private StandardRoom() {
        walls = new ArrayList<HitboxRectangle>();

        /* North Door */
        DOORS.add(new HitboxRectangle(WIDTH / 2 - DOOR_WIDTH / 2, 0, DOOR_WIDTH, DOOR_HEIGHT));
        /* South Door */
        DOORS.add(new HitboxRectangle(WIDTH / 2 - DOOR_WIDTH / 2, HEIGHT - DOOR_HEIGHT, DOOR_WIDTH, DOOR_HEIGHT));
        /* West Door */
        DOORS.add(new HitboxRectangle(0, HEIGHT / 2 - DOOR_WIDTH / 2, DOOR_HEIGHT, DOOR_WIDTH));
        /* East Door */
        DOORS.add(new HitboxRectangle(WIDTH - DOOR_HEIGHT, HEIGHT / 2 - DOOR_WIDTH / 2, DOOR_HEIGHT, DOOR_WIDTH));

        /* North Wall */
        walls.add(new HitboxRectangle(0, 0, WIDTH, WALL_THICKNESS));
        /* South Wall */
        walls.add(new HitboxRectangle(0, HEIGHT - WALL_THICKNESS, WIDTH, WALL_THICKNESS));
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
        return new HitboxRectangle(WALL_THICKNESS, WALL_THICKNESS, WIDTH - WALL_THICKNESS * 2,
                HEIGHT - WALL_THICKNESS * 2);
    }

    public static HitboxRectangle getDoor(Direction d) {
        switch (d) {
        case UP:
            return DOORS.get(0);
        case DOWN:
            return DOORS.get(1);
        case LEFT:
            return DOORS.get(2);
        case RIGHT:
            return DOORS.get(3);
        }

        throw new IllegalArgumentException();
    }

    public static Hitbox getExitCoordinate(Direction d) {
        HitboxRectangle h;
        short sign = 1;
        boolean divideHeight = false;
        switch (d) {
        case UP:
            h = getDoor(Direction.DOWN);
            return new Hitbox(h.getX() + (h.getWidth() / 2), h.getY() - h.getHeight());
        case DOWN:
            h = getDoor(Direction.UP);
            return new Hitbox(h.getX() + (h.getWidth()) / 2, h.getY() + 2 * h.getHeight());
        case LEFT:
            h = getDoor(Direction.RIGHT);
            return new Hitbox(h.getX() - h.getWidth(), h.getY() + (h.getHeight()) / 2);
        case RIGHT:
            h = getDoor(Direction.LEFT);
            return new Hitbox(h.getX() + 2 * h.getWidth(), h.getY() + (h.getHeight()) / 2);
        }

        throw new IllegalArgumentException();
    }

    public static List<HitboxRectangle> getWalls() {
        return Collections.unmodifiableCollection(walls).stream().collect(Collectors.toList());
    }
}
