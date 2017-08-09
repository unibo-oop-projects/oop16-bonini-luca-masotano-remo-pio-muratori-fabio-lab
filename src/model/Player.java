package model;

import java.util.ArrayList;
import java.util.Collection;

import javafx.geometry.Point2D;
import model.InputMovementStrategy.Direction;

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
     * @param y
     * @param width
     * @param height
     */
    public Player(final int x, final int y, final int width, final int height, final int steps) {
        c = new ArrayList();
        super.setHitbox(HitboxStaticFactory.getRectangularHitbox(x, y, width, height));
        super.setSteps(steps);
        super.setDirection(0);
    }

    @Override
    public Collection<Bullet> shoot() {
        // TODO Auto-generated method stub
        return null;
    }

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
