package model.map;

import java.util.Collection;
import java.util.List;

import model.Direction;
import model.entities.Enemy;
import model.entities.Item;
import model.hitbox.HitboxRectangle;

/**
 * 
 * Represents a the rooms of the game.
 *
 */
public interface Room {

    /**
     * Add all the spawned item to this room.
     * 
     * @param items
     *            A collection of items to add to this room.
     */
    void addAllItems(Collection<Item> items);

    /**
     * Getter for the items contained in this room.
     * 
     * @return A collection of items.
     */
    Collection<Item> gestAllItems();

    /**
     * Getter.
     * 
     * @return A list of enemies of this room.
     */
    List<Enemy> getEnemies();

    /**
     * 
     * @param door
     *            The door the player has passed through.
     * @return Return an index representing the room connected with the door
     *         given as parameter.
     */
    int getConnection(Direction door);

    /**
     * 
     * @param i
     *            The index representing the room connected with this room.
     */
    void addConnection(int i);

    /**
     * Add a door to this room.
     * 
     * @param d
     *            A door.
     */
    void addDoors(Direction d);

    /**
     * Add enemies to this room.
     * 
     * @param e
     *            A list of enemies.
     */
    void addEnemies(List<Enemy> e);

    /**
     * Add doors to this room.
     * 
     * @param d
     *            A list of doors
     */
    void addAllDoors(List<Direction> d);

    /**
     * Getter.
     * 
     * @return A list of Direction representing the doors of this room.
     */
    List<Direction> getDoors();

    /**
     * Getter.
     * 
     * @return The walls of this room.
     */
    List<HitboxRectangle> getWalls();

}