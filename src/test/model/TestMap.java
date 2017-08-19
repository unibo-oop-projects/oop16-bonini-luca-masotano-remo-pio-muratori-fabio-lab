package test.model;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

import org.junit.Test;

import model.GameModel;
import model.MyRoom;
import model.StandardRoom;
import model.Player.Direction;

public class TestMap {

    /**
     * Test the map and the change of room when the player touch the door.
     */
    @Test
    public void testRooms() {

        final GameModel gm = new GameModel();
        final MyRoom r = gm.getMap().getCurrentRoom();
        while (gm.getPlayer().getHitbox().getX() <= 800) {
            gm.update(new ArrayList<Direction>(Arrays.asList(Direction.RIGHT)), Optional.empty());
        }
        while (gm.getPlayer().getHitbox().getY() >= StandardRoom.getRoomSpace().getY()) {
            gm.update(new ArrayList<Direction>(Arrays.asList(Direction.UP)), Optional.empty());
        }
        if (r.equals(gm.getMap().getCurrentRoom())) {
            fail("Room not changed");
        }

    }

}
