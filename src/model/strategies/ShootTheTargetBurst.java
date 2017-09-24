package model.strategies;

import java.util.ArrayList;
import java.util.Collection;

import model.utils.ModelVariables;
import model.entities.Bullet;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

/**
 * Shoots the target with a burst of 4 bullets.
 */
public class ShootTheTargetBurst implements ShootingType {

    /**
     * 
     */
    private static final long serialVersionUID = -8908849999171645518L;
    private double limitfireRate;
    private int shots;
    private static final int DELAY = 20;

    /**
     *
     */
    public ShootTheTargetBurst() {
        limitfireRate = 1;
    }

    @Override
    public Collection<Bullet> shoot(final Hitbox from, final double delta, final double fireRate, final double damage,
            final double range, final double steps) {
        final Collection<Bullet> cb = new ArrayList<>();

        if (this.shots <= 0) {
            this.shots = 4;
            this.limitfireRate = fireRate;
        } else if (this.limitfireRate <= 0) {
            this.shots--;
            this.limitfireRate += DELAY;
            final double angle = Math.toDegrees(Math.atan2(ModelVariables.getPlayerPosition().getX() - from.getX(),
                    -(ModelVariables.getPlayerPosition().getY() - from.getY())));

            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), steps, damage, new BulletMovement(angle), range));

        } else {
            this.limitfireRate -= delta;
        }

        return cb;
    }

}