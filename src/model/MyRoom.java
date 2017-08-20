package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class MyRoom {

    private List<Enemy> e;
    private final List<Direction> d;
    //private final List<HitboxRectangle> doors;
    private final List<Integer> connections;
    private final StandardRoom sr;

    public MyRoom(final List<Direction> d, final List<Integer> c, final List<Enemy> e) {
        sr = StandardRoom.getStandardRoom();
        connections = c;
        //doors = new ArrayList<>();
        this.d = d;
        this.e = e;
        //generate(this.d);
    }

    public List<Enemy> getEnemies() {
        return e;
    }

    public int getConnection(Direction cd) {
        return connections.get(d.indexOf(cd));
    }

    public List<Direction> getDoors() {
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
