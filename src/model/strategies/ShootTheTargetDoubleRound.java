package model.strategies;

import java.util.ArrayList;
import java.util.Collection;

import model.GameModel;
import model.entities.Bullet;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

/**
 * Shoots the target in a cone range.
 */
public class ShootTheTargetDoubleRound implements ShootingType {

    /**
     * 
     */
    private static final long serialVersionUID = -7080545665198571334L;
    private final GameModel gm;
    private final double fireRate;
    private double limitfireRate;
    private static final double RANGE = 750;
    private static final double STEPS = 6;

    /**
     * @param gm
     *            GameModel
     * @param fireRate
     *            Rate of fire
     */
    public ShootTheTargetDoubleRound(final GameModel gm, final double fireRate) {
        this.gm = gm;
        this.fireRate = fireRate;
        limitfireRate = 1;
    }

    @Override
    public Collection<Bullet> shoot(final Hitbox from, final double delta) {
        final Collection<Bullet> cb = new ArrayList<>();

        if (this.limitfireRate <= 0) {
            this.limitfireRate = fireRate;
            final double angle = Math.toDegrees(Math.atan2(gm.getPlayer().getHitbox().getX() - from.getX(),
                    -(gm.getPlayer().getHitbox().getY() - from.getY())));

            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), STEPS, angle - 10, 1, new BulletMovement(),
                    RANGE));
            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), STEPS, angle, 1, new BulletMovement(),
                    RANGE));
            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), STEPS, angle + 10, 1, new BulletMovement(),
                    RANGE));

        } else {
            this.limitfireRate -= delta;
        }

        return cb;
    }

}