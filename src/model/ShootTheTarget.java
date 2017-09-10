package model;

import java.util.ArrayList;
import java.util.Collection;

public class ShootTheTarget implements ShootingType {

    /**
     * 
     */
    private static final long serialVersionUID = 3781962509028827625L;
    private final GameModel gm;

    public ShootTheTarget(final GameModel gm) {
        this.gm = gm;
    }

    @Override
    public Collection<Bullet> shoot(final Hitbox from) {
        final Collection<Bullet> cb = new ArrayList<>();
        final double angle = Math.toDegrees(Math.atan2(gm.getPlayer().getHitbox().getX() - from.getX(), -(gm.getPlayer().getHitbox().getY() - from.getY())));

        cb.add(new Bullet(new HitboxCircle(from.getX(), from.getY(), 10), 8, angle, 1, new BulletMovement(), 750));
        return cb;
    }

}