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
     * @param h
     *            The hitbox of this player.
     * @param steps
     *            Number of "steps" performed during a movement.
     */
    public Player(final HitboxCircle h, final double steps, final double damage, final double life) {
        super();
        c = new ArrayList<Direction>();
        super.setHitbox(h);
        super.setSteps(steps);
        super.setLife(life);
        super.setDamage(damage);
    }

    @Override
    public Collection<Bullet> shoot() {
        // TODO Auto-generated method stub
        return null;
    }

    /* Aggiungere Considere that RIGHT and LEFT can be pressed together. */
    @Override
    public void move() {
        HitboxCircle h = super.getHitbox();
        if (c.contains(Direction.RIGHT)) {
            h.changePosition(h.getX() + super.getSteps(), h.getY());
        }
        if (c.contains(Direction.LEFT)) {
            h.changePosition(h.getX() - super.getSteps(), h.getY());
        }
        if (c.contains(Direction.UP)) {
            h.changePosition(h.getX(), h.getY() + super.getSteps());
        }
        if (c.contains(Direction.DOWN)) {
            h.changePosition(h.getX(), h.getY() - super.getSteps());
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
