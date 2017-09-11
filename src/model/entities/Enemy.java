package model.entities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

import model.Direction;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;
import model.strategies.MovementStrategy;
import model.strategies.ShootingType;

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

    public Enemy(final HitboxCircle c, final double steps, final double damage, final double life,
            final ShootingType st, final MovementStrategy ms) {
        super();
        super.setHitbox(c);
        super.setSteps(steps);
        super.setContactDamage(damage);
        super.setLife(life);
        this.st = st;
        this.ms = ms;
    }

    @Override
    public Collection<Bullet> shoot(final double delta) {
        return st.shoot(this.getHitbox(), delta);
    }

    @Override
    public void move(final double delta) {
        // TODO Auto-generated method stub
        Hitbox h = ms.movement(super.getHitbox(), super.getSteps(), delta);
        super.getHitbox().changePosition(h.getX(), h.getY());
    }

}
