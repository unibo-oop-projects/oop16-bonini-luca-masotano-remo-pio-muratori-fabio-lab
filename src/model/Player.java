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
    private final HitboxCircle h;

    /**
     * 
     * @param h
     *            The hitbox of this player.
     * @param steps
     *            Number of "steps" performed during a movement.
     */
    public Player(final HitboxCircle h, final int steps) {
        super();
        c = new ArrayList<Direction>();
        this.h = h;
        super.setSteps(steps);
    }

    @Override
    public Collection<Bullet> shoot() {
        // TODO Auto-generated method stub
        return null;
    }

    /*Aggiungere Considere that RIGHT and LEFT can be pressed together.*/
    @Override
    public void move() {
        if (c.contains(Direction.RIGHT) && this.h.getX() + this.h.getRadius() < StandardRoom.getWidth()) {
            this.h.changePosition(this.h.getX() + super.getSteps(), this.h.getY());
        } 
        if (c.contains(Direction.LEFT) && this.h.getX() - this.h.getRadius() > 0) {
            this.h.changePosition(this.h.getX() - super.getSteps(), this.h.getY());
        }
        if (c.contains(Direction.UP) && this.h.getY() + this.h.getRadius() < StandardRoom.getHeight()) {
            this.h.changePosition(this.h.getX(), this.h.getY() + super.getSteps());
        }
        if (c.contains(Direction.DOWN) && this.h.getY() - this.getHitbox().getRadius() > 0) {
            this.h.changePosition(this.h.getX(), this.h.getY() - super.getSteps());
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

    @Override
    public HitboxCircle getHitbox() {
        // TODO Auto-generated method stub
        return null;
    }

}
