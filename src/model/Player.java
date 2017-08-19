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

    // private Collection<Direction> moveDirection;
    private double angle;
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
        // moveDirection = new ArrayList<Direction>();
        this.angle = 0;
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
                cb.add(new Bullet(c, 5, 90));
            }
            if (shootDirection.get().equals(Direction.LEFT)) {
                cb.add(new Bullet(c, 5, 270));
            }
            if (shootDirection.get().equals(Direction.UP)) {
                cb.add(new Bullet(c, 5, 0));
            }
            if (shootDirection.get().equals(Direction.DOWN)) {
                cb.add(new Bullet(c, 5, 180));
            }
        }

        return cb;
    }

    /* Aggiungere Considere that RIGHT and LEFT can be pressed together. */
    @Override
    public void move() {
        final double stepsx = super.getSteps() * Math.sin(angle * Math.PI / 180);
        final double stepsy = -super.getSteps() * Math.cos(angle * Math.PI / 180);

        super.getHitbox().changePosition(super.getHitbox().getX() + stepsx, super.getHitbox().getY() + stepsy);
    }

    public void setInputs(Collection<Direction> c, Optional<Direction> shoot) {
        // TODO Auto-generated method stub
        // this.moveDirection = c;
        angle = 0;
        if (c.contains(Direction.RIGHT)) {
            angle += 90;
        }
        if (c.contains(Direction.LEFT)) {
            angle += 270;
        }
        if (c.contains(Direction.UP)) {
            angle += 0;
        }
        if (c.contains(Direction.DOWN)) {
            angle += 180;
        }
        angle = c.size() > 1 ? angle/2 : angle;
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
