package model.strategies;

import java.util.ArrayList;
import java.util.Collection;

import model.GameModel;
import model.entities.Bullet;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

public class ShootTheTarget implements ShootingType {

    /**
     * 
     */
    private static final long serialVersionUID = 3781962509028827625L;
    private final GameModel gm;
    private double fireRate;
    private double limitfireRate;

    public ShootTheTarget(final GameModel gm, final double fireRate) {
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

            cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), 8, angle, 1, new BulletMovement(), 750));

        } else {
            this.limitfireRate -= delta;
        }

        return cb;
    }

}