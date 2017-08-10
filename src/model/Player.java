package model;

import java.util.ArrayList;
import java.util.Collection;

/**
 * 
 * Represents the player.
 *
 */
public class Player extends Character {

    private Collection<Direction> c;

    /**
     * 
     * @param x
     *            The coordinate x
     * @param y
     *            The coordinate y
     * @param width
     *            The width of the player
     * @param height
     *            The height of the player
     * @param steps
     *            Number of "steps" performed during a movement.
     */
    public Player(final double x, final double y, final double width, final double height, final double steps) {
        super();
        c = new ArrayList<Direction>();
        super.setHitbox(HitboxStaticFactory.getRectangularHitbox(x, y, width, height));
        super.setSteps(steps);
        super.setDirection(0);
    }

    @Override
    public Collection<Bullet> shoot() {
        // TODO Auto-generated method stub
        return null;
    }

    /*Aggiungere Considere that RIGHT and LEFT can be pressed together.*/
    @Override
    public void move() {
        if (c.contains(Direction.RIGHT)) {
            super.getHitbox().setOrigin(super.getX() + super.getSteps(), super.getY());
        } 
        if (c.contains(Direction.LEFT)) {
            super.getHitbox().setOrigin(super.getX() - super.getSteps(), super.getY());
        }
        if (c.contains(Direction.UP)) {
            super.getHitbox().setOrigin(super.getX(), super.getY() + super.getSteps());
        }
        if (c.contains(Direction.DOWN)) {
            super.getHitbox().setOrigin(super.getX(), super.getY() - super.getSteps());
        }
    }

    public void update(Collection<Direction> c) {
        // TODO Auto-generated method stub
        this.c = c;
        super.update();
    }

    /**
     * 
     * Represents all possible direction that a playable character can follow
     * with the user's input.
     *
     */
    public enum Direction {
        /**
         * The directions that a player can follow.
         */
        RIGHT, LEFT, UP, DOWN;
    }

}
