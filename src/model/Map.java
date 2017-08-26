package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Map {

    private final List<MyRoom> map;
    private int currentRoom;

    Map() {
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

    private void generate() {
        Random r = new Random();
        Random renemies = new Random();
        Random rdoors = new Random();
        ArrayList<Enemy> e = new ArrayList<>();
        ArrayList<Direction> doors = new ArrayList<>();
        ArrayList<Hitbox> position = new ArrayList<>();

        int limit = 10;
        int max = 1;

        MyRoom room = new MyRoom();
        position.add(new Hitbox(0, 0));
        map.add(room);

        for (int i = 0; i < max; i++) {
            MyRoom m = map.get(i);
            System.out.println("Generation of Room " + i);

            /* Generation of enemies */
            int maxEnemies = renemies.nextInt(5);
            for (int j = 0; j < maxEnemies; j++) {
                e.add(Enemies.getEnemy(EnemyType.getRandomEnemy()));
            }
            /* Generation of doors */
            int maxDoors = 1
                    + rdoors.nextInt(4); /* Between 0 and 4 (inclusive) */
            if (!m.getDoors().isEmpty()) {
                maxDoors = maxDoors - m.getDoors().size();
            }
            for (int j = 0; j < maxDoors; j++) {
                Direction d = Direction
                        .getRandomDirection(); /* Can return duplicate values */
                System.out.println("Created door " + d);
                Hitbox h = position.get(map.indexOf(m));
                // System.out.println("New position " + positionOf(h, d).getX()
                // + "," + positionOf(h, d).getY());
                MyRoom m2 = new MyRoom();
                // System.out.println("Door contain " + d + "? " +
                // doors.contains(d));
                // System.out.println("Position contain " + positionOf(h,
                // d).getX() + "," + positionOf(h, d).getY() + "? " +
                // position.contains(positionOf(h, d)));
                // System.out.println("Elements in position :" + position);
                if (!m.getDoors().contains(d) && !position.contains(positionOf(h, d)) && max <= limit) {
                    m.addDoors(d);
                    position.add(positionOf(h, d));
                    m2.addDoors(Direction.getOpposite(d));
                    m2.addConnection(map.indexOf(m));
                    map.add(m2);
                    m.addConnection(map.indexOf(m2));
                    max++;
                    System.out.println("Added Room " + map.indexOf(m2) + " at door " + d);

                } else if (!doors.contains(d) && position.contains(positionOf(h, d))) {
                    m2 = map.get(position.indexOf(positionOf(h, d)));
                    m.addDoors(d);
                    m.addConnection(map.indexOf(m2));
                    m2.addDoors(Direction.getOpposite(d));
                    m2.addConnection(map.indexOf(m));
                }
            }
            //m.addAllDoors(doors);
            m.addEnemies(e);

            doors.clear();
            e.clear();

        }
        
        position.clear();
        /*
         * map.add(new MyRoom(new ArrayList<>(Arrays.asList(Direction.UP)), new
         * ArrayList<>(Arrays.asList(1)), new ArrayList<>(Arrays.asList(new
         * Enemy(new HitboxCircle(800, 450, 30), 5, 1, 3, 20))))); map.add(new
         * MyRoom(new ArrayList<>(Arrays.asList(Direction.LEFT,
         * Direction.DOWN)), new ArrayList<>(Arrays.asList(2, 0)), new
         * ArrayList<>())); map.add(new MyRoom(new
         * ArrayList<>(Arrays.asList(Direction.RIGHT)), new
         * ArrayList<>(Arrays.asList(1)), new ArrayList<>()));
         */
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
