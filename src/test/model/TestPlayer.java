package test.model;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.Test;

import model.Player;
import model.Player.Direction;

public class TestPlayer {

    /**
     * Test the behavior of the Player class when it's moving in the space.
     */
    @Test
    public void testMovement() {
        Player p = new Player(0, 0, 50, 50, 5);
        p.update(new ArrayList<Direction>(Arrays.asList(Direction.UP)));
        assertEquals(5, p.getHitbox().getOriginY());
        p.update(new ArrayList<Direction>(Arrays.asList(Direction.RIGHT)));
        assertEquals(5, p.getHitbox().getOriginX());
        p = new Player(0, 0, 50, 50, 5);
        p.update(new ArrayList<Direction>(Arrays.asList(Direction.UP, Direction.RIGHT)));
        assertEquals(5, p.getHitbox().getOriginY());
        assertEquals(5, p.getHitbox().getOriginX());

        /*
         * p.update(new ArrayList<Direction>(Arrays.asList(Direction.RIGHT)));
         * p.update(new ArrayList<Direction>(Arrays.asList(Direction.DOWN)));
         * p.update(new ArrayList<Direction>(Arrays.asList(Direction.LEFT)));
         */

        // fail("Not yet implemented");
    }

}
