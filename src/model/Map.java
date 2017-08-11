package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import model.StandardRoom.CardinalDirection;

public class Map {

    private final List<MyRoom> map;
    private int currentRoom;

    Map() {
        map = new ArrayList<>();
        currentRoom = 0;
        generate();
    }

    public void changeRoomByDoor(final CardinalDirection c) {
        currentRoom = map.get(currentRoom).getConnection(c);
    }

    public MyRoom getCurrentRoom() {
        return map.get(currentRoom);
    }

    private void generate() {
        map.add(new MyRoom(new ArrayList<>(Arrays.asList(CardinalDirection.NORTH)), new ArrayList<>(Arrays.asList(1))));
        map.add(new MyRoom(new ArrayList<>(Arrays.asList(CardinalDirection.WEST, CardinalDirection.SOUTH)),
                new ArrayList<>(Arrays.asList(2, 0))));
        map.add(new MyRoom(new ArrayList<>(Arrays.asList(CardinalDirection.EAST)), new ArrayList<>(Arrays.asList(1))));
    }

}
