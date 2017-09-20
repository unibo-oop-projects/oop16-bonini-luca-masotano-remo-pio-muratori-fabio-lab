package model.map;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import model.Direction;
import model.entities.Enemies;
import model.entities.Enemy;
import model.entities.EnemyType;
import model.hitbox.Hitbox;

/**
 * 
 * Defines all the MyRooms that made up the map of the game.
 *
 */
public class Map implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -4658690721410765112L;
    private final List<MyRoom> gameMap;
    private int currentRoom;
    private int bossRoom;

    /**
     * Initialize all the variables and generate the map of the game.
     */
    public Map() {
        gameMap = new ArrayList<>();
        currentRoom = 0;
        generate();
    }

    /**
     * Change the current room based on the door the player have passed through.
     * @param c The direction where the door is.
     */
    public void changeRoomByDoor(final Direction c) {
        currentRoom = gameMap.get(currentRoom).getConnection(c);
    }

    /**
     * Getter.
     * @return An unmodifiable list of MyRoom.
     */
    public List<MyRoom> getAllRooms() {
        return Collections.unmodifiableList(gameMap);
    }

    /**
     * Getter.
     * @return The current MyRoom
     */
    public MyRoom getCurrentRoom() {
        return gameMap.get(currentRoom);
    }

    /**
     * Check if the current room is the boss room.
     * @return A boolean. True if the current room is the boss room, false otherwise.
     */
    public boolean isBossRoom() {
        return this.bossRoom == currentRoom;
    }

    /**
     * Check if the boss is alive.
     * @return A boolean. True if the boss is dead, false otherwise.
     */
    public boolean isBossDead() {
        return gameMap.get(this.bossRoom).getEnemies().isEmpty();
    }

    private void generate() {
        final Random renemies = new Random();
        final Random rdoors = new Random();
        final ArrayList<Enemy> e = new ArrayList<>();
        List<Direction> doors = new ArrayList<>();
        final ArrayList<Hitbox> position = new ArrayList<>();
        Direction d;
        int maxEnemies;
        final int maxEnemiesGeneratedPerRoom = 5;

        final int limitRoom = 10;
        int roomCreated = 1;

        MyRoom m = new MyRoom();
        position.add(new Hitbox(0, 0));
        gameMap.add(m);

        for (int i = 0; i < roomCreated; i++) {
            m = gameMap.get(i);
            System.out.println("Generation of Room " + i);

            /* Generation of doors */
            /* Between 0 and 3 (inclusive) */
            int maxDoors = 1 + rdoors.nextInt(Integer.MAX_VALUE) % 4;
            /* Can return duplicate values */
            doors = Direction.getRandomDirections();
            doors.removeAll(m.getDoors());
            System.out.println("Generation of Room " + i + ", doors: " + doors);
            if (maxDoors > 4 - m.getDoors().size()) {
                maxDoors = 4 - m.getDoors().size();
            }
            System.out.println("Generation of Room " + i + ", maxdoors: " + maxDoors);
            for (int j = 0; j < maxDoors; j++) {
                d = doors.get(j);
                System.out.println("Created door " + d);

                final Hitbox h = position.get(gameMap.indexOf(m));
                MyRoom m2 = new MyRoom();

                if (!m.getDoors().contains(d) && !position.contains(positionOf(h, d)) && roomCreated <= limitRoom) {
                    // The actual room doesn't have this door yet and this
                    // position is free
                    /* Generation of enemies */
                    maxEnemies = 1 + renemies.nextInt(maxEnemiesGeneratedPerRoom);
                    for (int k = 0; k < maxEnemies; k++) {
                        e.add(Enemies.getEnemy(EnemyType.getRandomEnemy()));
                    }
                    m.addDoors(d);
                    position.add(positionOf(h, d));
                    m2.addDoors(Direction.getOpposite(d));
                    m2.addConnection(gameMap.indexOf(m));
                    m2.addEnemies(e);
                    gameMap.add(m2);
                    m.addConnection(gameMap.indexOf(m2));
                    roomCreated++;
                    e.clear();
                    System.out.println("Added Room " + gameMap.indexOf(m2) + " at door " + d);

                } else if (!m.getDoors().contains(d) && position.contains(positionOf(h, d))) {
                    // The actual room doesn't have this door yet and this
                    // position is not free
                    m2 = gameMap.get(position.indexOf(positionOf(h, d)));
                    m.addDoors(d);
                    m.addConnection(gameMap.indexOf(m2));
                    m2.addDoors(Direction.getOpposite(d));
                    m2.addConnection(gameMap.indexOf(m));
                }
            }

        }

        m.getEnemies().clear();

        bossRoom = roomCreated - 1;
        m.getEnemies().add(Enemies.getEnemy(EnemyType.BOSS));

        position.clear();
    }

    private Hitbox positionOf(final Hitbox h, final Direction door) {
        switch (door) {
        case UP:
            return new Hitbox(h.getX(), h.getY() + 1);
        case DOWN:
            return new Hitbox(h.getX(), h.getY() - 1);
        case LEFT:
            return new Hitbox(h.getX() - 1, h.getY());
        default: /* case RIGHT */
            return new Hitbox(h.getX() + 1, h.getY());
        }
    }

}
