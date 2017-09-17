package model.ai;

import model.strategies.ChaseTheTarget;
import model.strategies.ShootRotatingCross;
import model.strategies.Shootless;
import model.strategies.Stactionary;

/**
 * 
 */
public class BossAI extends StandardAI {

    /**
     * 
     */
    private static final long serialVersionUID = 3243280974483954876L;
    private static final int PHASE2 = 25;

    /**
     * 
     */
    public BossAI() {
        super(new Stactionary(), new ShootRotatingCross(2));
    }

    @Override
    public void decide(final int currentHealth) {
        if (currentHealth <= PHASE2) {
            setMovement(new ChaseTheTarget());
            setShoot(new Shootless());
        }
    }
}
