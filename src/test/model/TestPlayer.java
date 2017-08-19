package test.model;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

import org.junit.Test;

import model.GameModel;
import model.HitboxCircle;
import model.Player;
import model.StandardRoom;
import model.Player.Direction;

public class TestPlayer {

    /**
     * Test the behavior of the Player class when it's moving in the space.
     */
    @Test
    public void testMovement() {
        GameModel gm = new GameModel();
        gm.getPlayer().getHitbox().getX();
        gm.update(new ArrayList<Direction>(Arrays.asList(Direction.UP)), Optional.empty());
        assertEquals(95, gm.getPlayer().getHitbox().getY(), 0.001);
        gm.update(new ArrayList<Direction>(Arrays.asList(Direction.UP)), Optional.empty());
        assertEquals(90, gm.getPlayer().getHitbox().getY(), 0.001);
        gm.update(new ArrayList<Direction>(Arrays.asList(Direction.RIGHT)), Optional.empty());
        assertEquals(105, gm.getPlayer().getHitbox().getX(), 0.001);
        gm = new GameModel();
        gm.update(new ArrayList<Direction>(Arrays.asList(Direction.UP, Direction.RIGHT)), Optional.empty());
        assertEquals(100 - gm.getPlayer().getSteps() * Math.sin(45 * Math.PI / 180), gm.getPlayer().getHitbox().getY(),
                0.001);
        assertEquals(100 + gm.getPlayer().getSteps() * Math.sin(45 * Math.PI / 180), gm.getPlayer().getHitbox().getX(),
                0.001);
        gm = new GameModel();
        gm.update(
                new ArrayList<Direction>(Arrays.asList(Direction.UP, Direction.RIGHT, Direction.DOWN, Direction.LEFT)),
                Optional.empty());
        assertEquals(100, gm.getPlayer().getHitbox().getY(), 0.001);
        assertEquals(95, gm.getPlayer().getHitbox().getX(), 0.001);
        /*
         * When you give four directions as parameters, the algorithm perform a
         * left movement.
         */
        // fail("Not yet implemented");
    }

    /**
     * Test the behavior of the Player class when it's moving in the space.
     */
    @Test
    public void testBoundaryCollision() {
        GameModel gm = new GameModel();
        Player p = gm.getPlayer();
        boolean go = true;
        double lastY = 1000;

        while (go) {
            gm.update(new ArrayList<Direction>(Arrays.asList(Direction.UP)), Optional.empty());
            if (lastY <= StandardRoom.getRoomSpace().getX() + p.getHitbox().getRadius()) {
                assertEquals(lastY, gm.getPlayer().getHitbox().getY(), 0.001);
                go = false;
            }
            lastY = p.getHitbox().getY();
        }
    }

}
