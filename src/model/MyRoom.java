package model;

import java.util.ArrayList;
import java.util.List;

import model.StandardRoom.CardinalDirection;

public class MyRoom {

    private List<Enemy> e;
    private final List<Hitbox> doors;
    private final StandardRoom sr;

    public MyRoom() {
        sr = StandardRoom.getStandardRoom();
        doors = new ArrayList<>();
        generate();
    }

    public List<Enemy> getEnemies() {
        return null;
    }

    public List<Hitbox> getDoors() {
        return doors;
    }

    public List<Hitbox> getWalls() {
        return sr.getWalls();
    }

    private void generate() {
        doors.add(sr.getDoor(CardinalDirection.NORTH));
        doors.add(sr.getDoor(CardinalDirection.SOUTH));
        doors.add(sr.getDoor(CardinalDirection.WEST));
        doors.add(sr.getDoor(CardinalDirection.EAST));
        e = null;
    }

}
