package model.strategies;

import java.util.ArrayList;
import java.util.Collection;

import model.utils.ModelVariables;
import model.entities.Bullet;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

/**
 * Shoots the target with 3 bullets in a cone's shape.
 */
public class ShootTheTargetDoubleRound implements ShootingType {

    /**
     * 
     */
    private static final long serialVersionUID = -7080545665198571334L;
    private double limitfireRate;

    /**
     *
     */
    public ShootTheTargetDoubleRound() {
        limitfireRate = 1;
    }

    @Override
    public Collection<Bullet> shoot(final Hitbox from, final double delta, final double fireRate, final double damage,
            final double range, final double steps) {
        final Collection<Bullet> cb = new ArrayList<>();

        if (this.limitfireRate <= 0) {
            this.limitfireRate = fireRate;
            final double angle = Math.toDegrees(Math.atan2(ModelVariables.getPlayerPosition().getX() - from.getX(),
                    -(ModelVariables.getPlayerPosition().getY() - from.getY())));

            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), steps, damage, new BulletMovement(angle - 10),
                    range));
            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), steps, damage, new BulletMovement(angle),
                    range));
            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), steps, damage, new BulletMovement(angle + 10),
                    range));

        } else {
            this.limitfireRate -= delta;
        }

        return cb;
    }

}