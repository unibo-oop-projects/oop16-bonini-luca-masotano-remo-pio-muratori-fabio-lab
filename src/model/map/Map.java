package model.map;

import java.util.List;

import model.Direction;

/**
 * 
 * Represents the map of the game, made up of all the MyRooms created.
 *
 */
public interface Map {

    /**
     * Change the current room based on the door the player have passed through.
     * @param c The direction where the door is.
     */
    void changeRoomByDoor(Direction c);

    /**
     * Getter.
     * @return An unmodifiable list of MyRoom.
     */
    List<GameRoom> getAllRooms();

    /**
     * Getter.
     * @return The current MyRoom
     */
    Room getCurrentRoom();

    /**
     * Check if the current room is the boss room.
     * @return A boolean. True if the current room is the boss room, false otherwise.
     */
    boolean isBossRoom();

    /**
     * Check if the boss is alive.
     * @return A boolean. True if the boss is dead, false otherwise.
     */
    boolean isBossDead();

}