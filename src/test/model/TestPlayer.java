package test.model;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.Test;

import model.GameModelImpl;
import model.entities.Player;
import model.map.StandardRoom;
import model.Direction;
import model.GameModel;

/**
 * 
 * Tests some behavior of the player class.
 *
 */
public class TestPlayer {

    private static final double DOUBLEDELTA = 0.001;
    private static final double MDELTA = 1;

    /**
     * Test the behavior of the Player class when it's moving in the space.
     */
    @Test
    public void testMovement() {
        final double angleTest3 = 45;
        final double initX = StandardRoom.getRoomSpace().getX() + StandardRoom.getRoomSpace().getWidth() / 2;
        final double initY = StandardRoom.getRoomSpace().getY() + StandardRoom.getRoomSpace().getHeight() / 2;
        GameModel gm = new GameModelImpl(false);

        gm.update(new ArrayList<Direction>(Arrays.asList(Direction.UP)), new ArrayList<>(), MDELTA);
        assertEquals(initY - gm.getPlayer().getSteps(), gm.getPlayer().getHitbox().getY(), DOUBLEDELTA);

        gm.update(new ArrayList<Direction>(Arrays.asList(Direction.DOWN)),
                new ArrayList<Direction>(Arrays.asList(Direction.UP)), MDELTA);
        assertEquals(initY, gm.getPlayer().getHitbox().getY(), DOUBLEDELTA);

        gm.update(new ArrayList<Direction>(Arrays.asList(Direction.RIGHT)),
                new ArrayList<Direction>(Arrays.asList(Direction.UP)), MDELTA);
        assertEquals(initX + gm.getPlayer().getSteps(), gm.getPlayer().getHitbox().getX(), DOUBLEDELTA);

        gm = new GameModelImpl(false);
        gm.update(new ArrayList<Direction>(Arrays.asList(Direction.UP, Direction.RIGHT)),
                new ArrayList<Direction>(Arrays.asList(Direction.UP)), MDELTA);
        assertEquals(initY - gm.getPlayer().getSteps() * Math.sin(angleTest3 * Math.PI / 180),
                gm.getPlayer().getHitbox().getY(), DOUBLEDELTA);
        assertEquals(initX + gm.getPlayer().getSteps() * Math.sin(angleTest3 * Math.PI / 180),
                gm.getPlayer().getHitbox().getX(), DOUBLEDELTA);

        gm = new GameModelImpl(false);

        gm.update(
                new ArrayList<Direction>(Arrays.asList(Direction.UP, Direction.RIGHT, Direction.DOWN, Direction.LEFT)),
                new ArrayList<Direction>(Arrays.asList(Direction.UP)), MDELTA);
        assertEquals(initY, gm.getPlayer().getHitbox().getY(), DOUBLEDELTA);
        assertEquals(initX, gm.getPlayer().getHitbox().getX(), DOUBLEDELTA);
    }

    /**
     * Test the boundary collision work.
     */
    @Test
    public void testBoundaryCollision() {
        final GameModel gm = new GameModelImpl(false);
        final Player p = gm.getPlayer();
        boolean go = true;
        double lastY = 1000;

        while (go) {
            gm.update(new ArrayList<Direction>(Arrays.asList(Direction.UP, Direction.RIGHT)),
                    new ArrayList<Direction>(Arrays.asList(Direction.UP)), 1);
            if (lastY <= StandardRoom.getRoomSpace().getY() + p.getHitbox().getRadius()) {
                assertEquals(lastY, gm.getPlayer().getHitbox().getY(), DOUBLEDELTA);
                go = false;
            }
            lastY = p.getHitbox().getY();
        }
    }

}
