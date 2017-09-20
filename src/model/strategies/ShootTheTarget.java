package model.strategies;

import java.util.ArrayList;
import java.util.Collection;

import model.ModelVariables;
import model.entities.Bullet;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

/**
 * 
 * Defines the ShootTheTarget strategy. ShootTheTarget is used to shoot the
 * player.
 */
public class ShootTheTarget implements ShootingType {

    /**
     * 
     */
    private static final long serialVersionUID = 3781962509028827625L;
    private double fireRate;
    private double limitfireRate;

    /**
     * 
     * @param fireRate The fire rate.
     */
    public ShootTheTarget(final double fireRate) {
        this.fireRate = fireRate;
        limitfireRate = 1;
    }

    @Override
    public Collection<Bullet> shoot(final Hitbox from, final double delta) {
        final Collection<Bullet> cb = new ArrayList<>();

        if (this.limitfireRate <= 0) {
            this.limitfireRate = fireRate;
            final double angle = Math.toDegrees(Math.atan2(ModelVariables.getPlayerPosition().getX() - from.getX(),
                    -(ModelVariables.getPlayerPosition().getY() - from.getY())));

            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), 8, 1, new BulletMovement(angle), 750));

        } else {
            this.limitfireRate -= delta;
        }

        return cb;
    }

}