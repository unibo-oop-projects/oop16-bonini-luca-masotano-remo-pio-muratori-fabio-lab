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
public class ShootTheTargetBurst implements ShootingType {

    /**
     * 
     */
    private static final long serialVersionUID = -8908849999171645518L;
    private final GameModel gm;
    private final double fireRate;
    private double limitfireRate;
    private static final double RANGE = 750;
    private static final double STEPS = 8;
    private int shots = 0;
    private static final int DELAY = 20;

    /**
     * @param gm
     *            GameModel
     * @param fireRate
     *            Rate of fire
     */
    public ShootTheTargetBurst(final GameModel gm, final double fireRate) {
        this.gm = gm;
        this.fireRate = fireRate;
        limitfireRate = 1;
    }

    @Override
    public Collection<Bullet> shoot(final Hitbox from, final double delta) {
        final Collection<Bullet> cb = new ArrayList<>();

        if (this.shots <= 0) {
            this.shots = 4;
            this.limitfireRate = fireRate;
        } else if (this.limitfireRate <= 0) {
            this.shots--;
            this.limitfireRate += DELAY;
            final double angle = Math.toDegrees(Math.atan2(gm.getPlayer().getHitbox().getX() - from.getX(),
                    -(gm.getPlayer().getHitbox().getY() - from.getY())));

            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), STEPS, 1, new BulletMovement(angle), RANGE));

        } else {
            this.limitfireRate -= delta;
        }

        return cb;
    }

}