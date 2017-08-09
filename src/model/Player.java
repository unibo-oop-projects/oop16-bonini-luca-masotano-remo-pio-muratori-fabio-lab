package model;

/**
 * 
 * Represents the player.
 *
 */
public class Player extends Character {

    /**
     * 
     * @param x
     * @param y
     * @param width
     * @param height
     */
    public Player(final int x, final int y, final int width, final int height, final int steps) {
        super.setHitbox(HitboxStaticFactory.getRectangularHitbox(x, y, width, height));
        super.setSteps(steps);
        super.setDirection(0);
    }

}
