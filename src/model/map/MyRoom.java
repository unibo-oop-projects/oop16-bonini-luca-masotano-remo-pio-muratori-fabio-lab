package model.map;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import model.Direction;
import model.entities.Enemy;
import model.hitbox.HitboxRectangle;

public class MyRoom implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -5753259252379074133L;
    private List<Enemy> e;
    private final List<Direction> d;
    // private final List<HitboxRectangle> doors;
    private final List<Integer> connections;

    public MyRoom(final List<Direction> d, final List<Integer> c, final List<Enemy> e) {
        connections = c;
        // doors = new ArrayList<>();
        this.d = d;
        this.e = e;
        // generate(this.d);
    }

    public MyRoom() {
        this(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    }

    public List<Enemy> getEnemies() {
        return this.e;
    }

    public int getConnection(Direction cd) {
        return this.connections.get(d.indexOf(cd));
    }

    public void addConnection(int i) {
        this.connections.add(i);
    }

    public void addDoors(Direction d) {
        this.d.add(d);
    }

    public void addEnemies(final List<Enemy> e) {
        this.e.addAll(e);
    }

    public void addAllDoors(List<Direction> d) {
        this.d.addAll(d);
    }

    public List<Direction> getDoors() {
        return this.d;
    }

    public List<HitboxRectangle> getWalls() {
        return StandardRoom.getWalls();
    }

    /*
     * private void generate(Collection<CardinalDirection> d) { d.forEach(t -> {
     * doors.add(sr.getDoor(t)); }); e = null; }
     */
}
