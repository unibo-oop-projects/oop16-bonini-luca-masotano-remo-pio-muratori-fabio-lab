package model.map;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import model.Direction;
import model.entities.Enemy;
import model.entities.Item;
import model.hitbox.HitboxRectangle;

/**
 * 
 * Defines a Room, which contains doors and enemies.
 *
 */
public class MyRoom implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -5753259252379074133L;
    private List<Enemy> e;
    private final List<Direction> d;
    private final List<Integer> connections;
    private final Collection<Item> items;

    /**
     * Constructs a new room.
     * 
     * @param d
     *            A list of doors.
     * @param c
     *            A list of connections.
     * @param e
     *            A list of enemies.
     */
    public MyRoom(final List<Direction> d, final List<Integer> c, final List<Enemy> e) {
        connections = c;
        this.d = d;
        this.e = e;
        items = new ArrayList<>();
    }

    /**
     * Construct an empty room.
     */
    public MyRoom() {
        this(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    }

    /**
     * Add all the spawned item to this room.
     * 
     * @param items
     *            A collection of items to add to this room.
     */
    public void addAllItems(final Collection<Item> items) {
        this.items.addAll(items);
    }

    /**
     * Getter for the items contained in this room.
     * 
     * @return A collection of items.
     */
    public Collection<Item> gestAllItems() {
        return this.items;
    }

    /**
     * Getter.
     * 
     * @return A list of enemies of this room.
     */
    public List<Enemy> getEnemies() {
        return this.e;
    }

    /**
     * 
     * @param door
     *            The door the player has passed through.
     * @return Return an index representing the room connected with the door
     *         given as parameter.
     */
    public int getConnection(final Direction door) {
        return this.connections.get(d.indexOf(door));
    }

    /**
     * 
     * @param i
     *            The index representing the room connected with this room.
     */
    public void addConnection(final int i) {
        this.connections.add(i);
    }

    /**
     * Add a door to this room.
     * 
     * @param d
     *            A door.
     */
    public void addDoors(final Direction d) {
        if (!this.d.contains(d)) {
            this.d.add(d);
        }
    }

    /**
     * Add enemies to this room.
     * 
     * @param e
     *            A list of enemies.
     */
    public void addEnemies(final List<Enemy> e) {
        this.e.addAll(e);
    }

    /**
     * Add doors to this room.
     * 
     * @param d
     *            A list of doors
     */
    public void addAllDoors(final List<Direction> d) {
        d.forEach(t -> {
            this.addDoors(t);
        });
        // this.d.addAll(d);
    }

    /**
     * Getter.
     * 
     * @return A list of Direction representing the doors of this room.
     */
    public List<Direction> getDoors() {
        return this.d;
    }

    /**
     * Getter.
     * 
     * @return The walls of this room.
     */
    public List<HitboxRectangle> getWalls() {
        return StandardRoom.getWalls();
    }
}