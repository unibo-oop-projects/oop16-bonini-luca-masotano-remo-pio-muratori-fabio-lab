package model.entities;

import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;
import model.strategies.MovementStrategy;

public class Bullet extends MovableEntity {

    /**
     * 
     */
    private static final long serialVersionUID = 1466705058995317346L;
    private double range;
    private final MovementStrategy ms;

    public Bullet(final HitboxCircle h, final double steps, final double damage, final MovementStrategy ms,
            final double range) {
        super(h, steps, damage);
        this.range = range;
        this.ms = ms;
    }

    @Override
    protected void performMove(double delta) {
        final Hitbox x = ms.movement(super.getHitbox(), super.getSteps(), delta);
        super.getHitbox().changePosition(x.getX(), x.getY());
        range -= super.getSteps() * delta;
    }

    public boolean isDead() {
        return range <= 0;
    }
}
