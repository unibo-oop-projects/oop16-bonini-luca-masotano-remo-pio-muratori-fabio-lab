package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public final class StandardRoom {

    private static final StandardRoom SR = new StandardRoom();
    private List<Hitbox> doors;
    private List<Hitbox> walls;

    private StandardRoom() {
        doors = new ArrayList<Hitbox>();
        walls = new ArrayList<Hitbox>();
    }

    public static StandardRoom getStandardRoom() {
        return SR;
    }

    public Hitbox getDoor(CardinalDirection d) {
        switch (d) {
        case NORTH:
            return doors.get(0);
        case SOUTH:
            return doors.get(0);
        case WEST:
            return doors.get(0);
        case EAST:
            return doors.get(0);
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
