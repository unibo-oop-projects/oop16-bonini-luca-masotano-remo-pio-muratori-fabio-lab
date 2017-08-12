package test.model;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.Test;

import model.GameModel;
import model.HitboxCircle;
import model.Player;
import model.Player.Direction;

public class TestPlayer {

    /**
     * Test the behavior of the Player class when it's moving in the space.
     */
    @Test
    public void testMovement() {
        GameModel gm = new GameModel();
        gm.update(new ArrayList<Direction>(Arrays.asList(Direction.UP)), false);
        assertEquals(35, gm.getPlayer().getHitbox().getY(), 0.001);
        gm.update(new ArrayList<Direction>(Arrays.asList(Direction.RIGHT)), false);
        assertEquals(35, gm.getPlayer().getHitbox().getX(), 0.001);
        gm = new GameModel();
        gm.update(new ArrayList<Direction>(Arrays.asList(Direction.UP, Direction.RIGHT)), false);
        assertEquals(35, gm.getPlayer().getHitbox().getY(), 0.001);
        assertEquals(35, gm.getPlayer().getHitbox().getX(), 0.001);

        /*
         * p.update(new ArrayList<Direction>(Arrays.asList(Direction.RIGHT)));
         * p.update(new ArrayList<Direction>(Arrays.asList(Direction.DOWN)));
         * p.update(new ArrayList<Direction>(Arrays.asList(Direction.LEFT)));
         */

        // fail("Not yet implemented");
    }

}
