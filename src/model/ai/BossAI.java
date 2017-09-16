package model.ai;

import model.strategies.ChaseTheTarget;
import model.strategies.MovementStrategy;
import model.strategies.ShootingType;
import model.strategies.Shootless;

/**
 * 
 */
public class BossAI extends StandardAI {

    /**
     * @param ms
     *            Movement Strategy
     * @param st
     *            Shooting Type
     */
    public BossAI(final MovementStrategy ms, final ShootingType st) {
        super(ms, st);
    }

    @Override
    public void decide(final int currentHealth) {
        if (currentHealth <= 50) {
            setMovement(new ChaseTheTarget());
            setShoot(new Shootless());
        }
    }
}
