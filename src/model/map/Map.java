package model.map;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import model.Direction;
import model.GameModel;
import model.entities.Enemies;
import model.entities.Enemy;
import model.entities.EnemyType;
import model.hitbox.Hitbox;

public class Map implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -4658690721410765112L;
    private final List<MyRoom> map;
    private int currentRoom;
    private int bossRoom;

    public Map() {
        map = new ArrayList<>();
        currentRoom = 0;
        generate();
    }

    public void changeRoomByDoor(final Direction c) {
        currentRoom = map.get(currentRoom).getConnection(c);
    }

    public List<MyRoom> getAllRooms() {
        return Collections.unmodifiableList(map);
    }

    public MyRoom getCurrentRoom() {
        return map.get(currentRoom);
    }

    public boolean isBossRoom() {
        return this.bossRoom == currentRoom;
    }

    public boolean isBossDead() {
        return map.get(this.bossRoom).getEnemies().isEmpty();
    }

    private void generate() {
        final Random r = new Random();
        final Random renemies = new Random();
        final Random rdoors = new Random();
        final ArrayList<Enemy> e = new ArrayList<>();
        List<Direction> doors = new ArrayList<>();
        final ArrayList<Hitbox> position = new ArrayList<>();
        Direction d;
        int maxEnemies;

        final int limitRoom = 10;
        int roomCreated = 1;

        MyRoom m = new MyRoom();
        position.add(new Hitbox(0, 0));
        map.add(m);

        for (int i = 0; i < roomCreated; i++) {
            m = map.get(i);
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

                final Hitbox h = position.get(map.indexOf(m));
                MyRoom m2 = new MyRoom();

                if (!m.getDoors().contains(d) && !position.contains(positionOf(h, d)) && roomCreated <= limitRoom) {
                    // The actual room doesn't have this door yet and this
                    // position is free
                    /* Generation of enemies */
                    maxEnemies = 1 + renemies.nextInt(5);
                    for (int k = 0; k < maxEnemies; k++) {
                        e.add(Enemies.getEnemy(EnemyType.getRandomEnemy()));
                    }
                    m.addDoors(d);
                    position.add(positionOf(h, d));
                    m2.addDoors(Direction.getOpposite(d));
                    m2.addConnection(map.indexOf(m));
                    m2.addEnemies(e);
                    map.add(m2);
                    m.addConnection(map.indexOf(m2));
                    roomCreated++;
                    e.clear();
                    System.out.println("Added Room " + map.indexOf(m2) + " at door " + d);

                } else if (!m.getDoors().contains(d) && position.contains(positionOf(h, d))) {
                    // The actual room doesn't have this door yet and this
                    // position is not free
                    m2 = map.get(position.indexOf(positionOf(h, d)));
                    m.addDoors(d);
                    m.addConnection(map.indexOf(m2));
                    m2.addDoors(Direction.getOpposite(d));
                    m2.addConnection(map.indexOf(m));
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
