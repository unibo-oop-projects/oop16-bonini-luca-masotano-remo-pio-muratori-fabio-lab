package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import model.StandardRoom.CardinalDirection;

public class MyRoom {

    private List<Enemy> e;
    private final List<CardinalDirection> d;
    //private final List<HitboxRectangle> doors;
    private final List<Integer> connections;
    private final StandardRoom sr;

    public MyRoom(final List<CardinalDirection> d, final List<Integer> c) {
        sr = StandardRoom.getStandardRoom();
        connections = c;
        //doors = new ArrayList<>();
        this.d = d;
        //generate(this.d);
    }

    public List<Enemy> getEnemies() {
        return null;
    }

    public int getConnection(CardinalDirection cd) {
        return connections.get(d.indexOf(cd));
    }

    public List<CardinalDirection> getDoors() {
        return d;
    }

    public List<HitboxRectangle> getWalls() {
        return sr.getWalls();
    }

    /*private void generate(Collection<CardinalDirection> d) {
        d.forEach(t -> {
            doors.add(sr.getDoor(t));
        });
        e = null;
    }*/

}
