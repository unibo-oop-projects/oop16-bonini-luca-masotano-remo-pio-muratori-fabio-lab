package model;

import java.util.ArrayList;
import java.util.Collection;

/**
 * 
 * Represents the player.
 *
 */
public class Player<T extends HitboxCircle> extends Character<T> {

    private Collection<Direction> c;

    /**
     * 
     * @param h
     *            The hitbox of this player.
     * @param steps
     *            Number of "steps" performed during a movement.
     */
    public Player(final T h, final int steps) {
        super();
        c = new ArrayList<Direction>();
        super.setHitbox(h);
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
        if (c.contains(Direction.RIGHT) && this.getX() + this.getHitbox().getRadius() < StandardRoom.getWidth()) {
            super.getHitbox().changePosition(super.getX() + super.getSteps(), super.getY());
        } 
        if (c.contains(Direction.LEFT) && this.getX() - this.getHitbox().getRadius() > 0) {
            super.getHitbox().changePosition(super.getX() - super.getSteps(), super.getY());
        }
        if (c.contains(Direction.UP) && this.getY() + this.getHitbox().getRadius() > StandardRoom.getHeight()) {
            super.getHitbox().changePosition(super.getX(), super.getY() + super.getSteps());
        }
        if (c.contains(Direction.DOWN) && this.getY() - this.getHitbox().getRadius() > 0) {
            super.getHitbox().changePosition(super.getX(), super.getY() - super.getSteps());
        }
    }

    public void setInputs(Collection<Direction> c) {
        // TODO Auto-generated method stub
        this.c = c;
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
