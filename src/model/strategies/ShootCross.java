package model.strategies;

import java.util.ArrayList;
import java.util.Collection;

import model.entities.Bullet;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

/**
 * Shoots the target in a cone range.
 */
public class ShootCross implements ShootingType {

    /**
     * 
     */
    private static final long serialVersionUID = -4198166860927528270L;
    private final double fireRate;
    private double limitfireRate;
    private static final double RANGE = 750;
    private static final double STEPS = 4;

    /**
     * @param fireRate
     *            Rate of fire
     */
    public ShootCross(final double fireRate) {
        this.fireRate = fireRate;
        limitfireRate = 1;
    }

    @Override
    public Collection<Bullet> shoot(final Hitbox from, final double delta) {
        final Collection<Bullet> cb = new ArrayList<>();

        if (this.limitfireRate <= 0) {
            this.limitfireRate = fireRate;

            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), STEPS, 1, new BulletMovement(0), RANGE));
            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), STEPS, 1, new BulletMovement(90), RANGE));
            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), STEPS, 1, new BulletMovement(90 * 2),
                    RANGE));
            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), STEPS, 1, new BulletMovement(90 * 3),
                    RANGE));

        } else {
            this.limitfireRate -= delta;
        }

        return cb;
    }

}