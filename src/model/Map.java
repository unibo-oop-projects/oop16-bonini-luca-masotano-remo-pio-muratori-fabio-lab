package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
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
        map.add(new MyRoom(new ArrayList<>(Arrays.asList(Direction.UP)), new ArrayList<>(Arrays.asList(1)),
                new ArrayList<>(Arrays.asList(new Enemy(new HitboxCircle(800, 450, 30), 5, 1, 3, 20)))));
        map.add(new MyRoom(new ArrayList<>(Arrays.asList(Direction.LEFT, Direction.DOWN)),
                new ArrayList<>(Arrays.asList(2, 0)), new ArrayList<>()));
        map.add(new MyRoom(new ArrayList<>(Arrays.asList(Direction.RIGHT)), new ArrayList<>(Arrays.asList(1)),
                new ArrayList<>()));
    }

}
