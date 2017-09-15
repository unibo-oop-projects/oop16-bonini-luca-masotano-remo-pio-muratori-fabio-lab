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

    public Bullet(final HitboxCircle h, final double steps, final double damage,
            final MovementStrategy ms, final double range) {
        super(h, ms, steps, damage);
        this.range = range;
    }

    @Override
    public void move(final double delta) {
        super.move(delta);
        range -= super.getSteps() * delta;
    }

    public boolean isDead() {
        return range <= 0;
    }
}
