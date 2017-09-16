package model.strategies;

import java.util.ArrayList;
import java.util.Collection;

import model.entities.Bullet;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

/**
 * Shoots the target in a cone range.
 */
public class ShootRotatingCross implements ShootingType {

    /**
     * 
     */
    private static final long serialVersionUID = -4198166860927528270L;
    private final double fireRate;
    private double limitfireRate;
    private static final double RANGE = 2000;
    private static final double STEPS = 10;
    private double angle;

    /**
     * @param fireRate
     *            Rate of fire
     */
    public ShootRotatingCross(final double fireRate) {
        this.fireRate = fireRate;
        limitfireRate = 1;
    }

    @Override
    public Collection<Bullet> shoot(final Hitbox from, final double delta) {
        final Collection<Bullet> cb = new ArrayList<>();

        if (this.limitfireRate <= 0) {
            this.limitfireRate = fireRate;

            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), STEPS, 1, new BulletMovement(angle),
                    RANGE));
            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), STEPS, 1, new BulletMovement(angle + 90),
                    RANGE));
            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), STEPS, 1,
                    new BulletMovement(angle + 90 * 2), RANGE));
            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), STEPS, 1,
                    new BulletMovement(angle + 90 * 3), RANGE));

            angle += 4;

            if (angle >= 360) {
                angle = 0;
            }

        } else {
            this.limitfireRate -= delta;
        }

        return cb;
    }

}