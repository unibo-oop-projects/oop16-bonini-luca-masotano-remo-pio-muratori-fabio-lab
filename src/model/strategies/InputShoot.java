package model.strategies;

import java.util.ArrayList;
import java.util.Collection;

import model.Direction;
import model.ModelVariables;
import model.entities.Bullet;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

/**
 * 
 * Defines the shooting type followed by the player.
 *
 */
public class InputShoot implements ShootingType {

    /**
     * 
     */
    private static final long serialVersionUID = 5877810118595591688L;
    private final double fireRate;
    private double limitFireRate;

    /**
     * Constructs a new InputShoot.
     * @param fireRate The fire rate.
     */
    public InputShoot(final double fireRate) {
        this.fireRate = fireRate;
        this.limitFireRate = 1;
    }

    @Override
    public Collection<Bullet> shoot(final Hitbox from, final double delta) {
        final Collection<Bullet> cb = new ArrayList<>();

        if (this.limitFireRate <= 0) {

            final HitboxCircle c = new HitboxCircle(from.getX(), from.getY(), 10);
            if (!ModelVariables.getShootDirection().isEmpty()) {
                this.limitFireRate = fireRate;

                final Direction[] d = ModelVariables.getShootDirection().toArray(new Direction[4]);
                final int size = ModelVariables.getShootDirection().size() - 1;
                final double angle = d[size].getAngle();

                cb.add(new Bullet(c, 8, 1, new BulletMovement(angle), 700));
            }

        } else {
            this.limitFireRate -= delta;
        }

        return cb;
    }

}
