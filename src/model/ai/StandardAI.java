package model.ai;

import java.util.Collection;

import model.entities.Bullet;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;
import model.strategies.MovementStrategy;
import model.strategies.ShootingType;

/**
 * 
 */
public class StandardAI implements AI {

    private final MovementStrategy currentMS;
    private final ShootingType currentST;

    /**
     * @param ms
     *            Movement Strategy
     * @param st
     *            Shooting Type
     */
    public StandardAI(final MovementStrategy ms, final ShootingType st) {
        this.currentMS = ms;
        this.currentST = st;
    }

    @Override
    public void decide(final int currentHealth) {

    }

    @Override
    public Collection<Bullet> shoot(final Hitbox from, final double delta) {
        return currentST.shoot(from, delta);
    }

    @Override
    public Hitbox move(final HitboxCircle h, final double steps, final double delta) {
        return currentMS.movement(h, steps, delta);
    }

}
