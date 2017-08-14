package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

/**
 * 
 * Represents the player.
 *
 */
public class Player extends Character {

    private Collection<Direction> moveDirection;
    private Optional<Direction> shootDirection;

    /**
     * 
     * @param h
     *            The hitbox of this player.
     * @param steps
     *            Number of "steps" performed during a movement.
     */
    public Player(final HitboxCircle h, final double steps, final double damage, final double life) {
        super();
        moveDirection = new ArrayList<Direction>();
        super.setHitbox(h);
        super.setSteps(steps);
        super.setLife(life);
        super.setDamage(damage);
    }

    @Override
    public Collection<Bullet> shoot() {
        Collection<Bullet> cb = new ArrayList();
        HitboxCircle c = new HitboxCircle(super.getHitbox().getX(), super.getHitbox().getY(), 10);
        if (shootDirection.isPresent()) {
            if (shootDirection.get().equals(Direction.RIGHT)) {
                cb.add(new Bullet(c, 5, 0));
            }
            if (shootDirection.get().equals(Direction.LEFT)) {
                cb.add(new Bullet(c, 5, 180));
            }
            if (shootDirection.get().equals(Direction.UP)) {
                cb.add(new Bullet(c, 5, 90));
            }
            if (shootDirection.get().equals(Direction.DOWN)) {
                cb.add(new Bullet(c, 5, 270));
            }
        }

        return cb;
    }

    /* Aggiungere Considere that RIGHT and LEFT can be pressed together. */
    @Override
    public void move() {
        HitboxCircle h = super.getHitbox();
        if (moveDirection.contains(Direction.RIGHT)) {
            h.changePosition(h.getX() + super.getSteps(), h.getY());
        }
        if (moveDirection.contains(Direction.LEFT)) {
            h.changePosition(h.getX() - super.getSteps(), h.getY());
        }
        if (moveDirection.contains(Direction.UP)) {
            h.changePosition(h.getX(), h.getY() + super.getSteps());
        }
        if (moveDirection.contains(Direction.DOWN)) {
            h.changePosition(h.getX(), h.getY() - super.getSteps());
        }
    }

    public void setInputs(Collection<Direction> c, Optional<Direction> shoot) {
        // TODO Auto-generated method stub
        this.moveDirection = c;
        this.shootDirection = shoot;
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
