package model.ai;

import model.strategies.ChaseTheTarget;
import model.strategies.ShootCross;
import model.strategies.ShootRotatingCross;
import model.strategies.ShootTheTarget;
import model.strategies.Stactionary;

/**
 * 
 */
public class BossAI extends StandardAI {

    /**
     * 
     */
    private static final long serialVersionUID = 3243280974483954876L;
    private static final int PHASE2 = 50;
    private static final int SECOND = 60;
    private static final int SECONDPLUS = 120;
    private int c;

    /**
     * 
     */
    public BossAI() {
        super(new Stactionary(), new ShootRotatingCross(2));
    }

    @Override
    public void decide(final int currentHealth) {
        if (currentHealth <= PHASE2) {
            if (c == 0) {
                setMovement(new ChaseTheTarget());
                setShoot(new ShootTheTarget(10));

            } else if (c == SECOND) {
                setMovement(new ChaseTheTarget());
                setShoot(new ShootCross(10));
            }
            c++;

            if (c == SECONDPLUS) {
                c = 0;
            }
        }
    }
}
