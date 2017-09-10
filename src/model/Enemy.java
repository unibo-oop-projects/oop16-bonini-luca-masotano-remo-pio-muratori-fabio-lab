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
    private MovementStrategy ms;
    private ShootingType st;
    private double limitRateOfFire;

    public Enemy(final HitboxCircle c, final double steps, final double damage, final double life, final int rateOfFire,
            final ShootingType st, final MovementStrategy ms) {
        super();
        super.setHitbox(c);
        super.setSteps(steps);
        super.setContactDamage(damage);
        super.setLife(life);
        super.setRateOfFire(rateOfFire);
        this.limitRateOfFire = 1;
        this.st = st;
        this.ms = ms;
    }

    @Override
    public Collection<Bullet> shoot(final double delta) {
        Collection<Bullet> cb = new ArrayList<>();

        if (this.limitRateOfFire <= 0) {
            this.limitRateOfFire = super.getRateOfFire();

            cb = st.shoot(this.getHitbox());
        } else {
            this.limitRateOfFire -= delta;
        }

        return cb;
    }

    @Override
    public void move(final double delta) {
        // TODO Auto-generated method stub
        ms.movement(super.getHitbox(), super.getSteps(), 0);
    }

}
