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
     * 
     */
    private static final long serialVersionUID = 3243280974483954876L;
    private static final int PHASE2 = 50;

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
        if (currentHealth <= PHASE2) {
            setMovement(new ChaseTheTarget());
            setShoot(new Shootless());
        }
    }
}
