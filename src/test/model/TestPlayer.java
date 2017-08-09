package test.model;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.Test;

import model.Player;
import model.Player.Direction;

public class TestPlayer {

    @Test
    public void testMovement() {
        final Player p = new Player(0, 0, 50, 50, 5);
        p.update(new ArrayList<Direction>(Arrays.asList(Direction.UP)));
        /*p.update(new ArrayList<Direction>(Arrays.asList(Direction.RIGHT)));
        p.update(new ArrayList<Direction>(Arrays.asList(Direction.DOWN)));
        p.update(new ArrayList<Direction>(Arrays.asList(Direction.LEFT)));*/

        assertEquals(5, p.getHitbox().getOriginY());
        
        //fail("Not yet implemented");
    }

}
