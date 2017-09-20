package model.entities;

import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;
import model.strategies.MovementStrategy;

/**
 * 
 * Represents the bullets shot in the game.
 *
 */
public class Bullet extends MovableEntity {

    /**
     * 
     */
    private static final long serialVersionUID = 1466705058995317346L;
    private double range;
    private final MovementStrategy ms;

    /**
     * 
     * @param h
     *            The HitboxCircle of the Bullet.
     * @param steps
     *            The number of steps performed during the movement. Represents
     *            the speed of this entity.
     * @param damage
     *            The damage made by this entity when it hit another entity.
     * @param ms
     *            The MovementStrategy followed by this enemy.
     * @param range
     *            The range of the Bullet.
     */
    public Bullet(final HitboxCircle h, final double steps, final double damage, final MovementStrategy ms,
            final double range) {
        super(h, steps, damage);
        this.range = range;
        this.ms = ms;
    }

    @Override
    protected void performMove(final double delta) {
        final Hitbox x = ms.movement(super.getHitbox(), super.getSteps(), delta);
        super.getHitbox().changePosition(x.getX(), x.getY());
        range -= super.getSteps() * delta;
    }

    /**
     * Check if the bullet has gone out of range.
     * @return A boolean. True if the bullet is out of range, false otherwise.
     */
    public boolean isDead() {
        return range <= 0;
    }
}
