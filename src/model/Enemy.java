package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/**
 * 
 * Represents all the types of enemy.
 *
 */
public class Enemy extends Character {

    /**
     * 
     */
    private static final long serialVersionUID = 7584451913576603917L;
    private MovementStrategy ms = new Stactionary();
    private int limitRateOfFire;

    public Enemy(final HitboxCircle c, final double steps, final double damage, final double life,
            final int rateOfFire) {
        super();
        super.setHitbox(c);
        super.setSteps(steps);
        super.setContactDamage(damage);
        super.setLife(life);
        super.setRateOfFire(rateOfFire);
        this.limitRateOfFire = 1;
    }

    @Override
    public Collection<Bullet> shoot() {
        Collection<Bullet> cb = new ArrayList();
        this.limitRateOfFire--;

        if (this.limitRateOfFire == 0) {
            this.limitRateOfFire = super.getRateOfFire();
            final HitboxCircle c = GameModel.getGameModel().getPlayer().getHitbox();

            final double angle = Math
                    .toDegrees(Math.atan2(c.getX() - super.getHitbox().getX(), -(c.getY() - super.getHitbox().getY())));
            cb.add(new Bullet(new HitboxCircle(super.getHitbox().getX(), super.getHitbox().getY(), 10), 8, angle, 1));
        }
        return cb;
    }

    @Override
    public void move() {
        // TODO Auto-generated method stub
        ms.movement(super.getHitbox(), super.getSteps(), 0);
    }

}
