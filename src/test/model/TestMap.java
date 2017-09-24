package test.model;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.Test;

import model.GameModelImpl;
import util.Pair;
import model.Direction;
import model.GameModel;

/**
 * 
 * Test the map.
 *
 */
public class TestMap {

    private static final double MDELTA = 1;
    private static final Pair<Double, Double> MIDCOORDINATES = new Pair<>(800.0, 450.0);

    /**
     * Test the map and the change of room when the player pass through the
     * door.
     */
    @Test
    public void testRooms() {
        GameModel gm;
        int i = 0;
        do {
            gm = new GameModelImpl(false);
        } while (!gm.getMap().getCurrentRoom().getDoors().contains(Direction.UP));

        while (!gm.roomChanged() && i <= MIDCOORDINATES.getY()) {
            i += gm.getPlayer().getSteps();
            gm.update(new ArrayList<Direction>(Arrays.asList(Direction.UP)), new ArrayList<>(), MDELTA);
        }
    }

}
