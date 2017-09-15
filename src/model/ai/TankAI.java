package model.ai;

import model.strategies.ChaseTheTarget;
import model.strategies.MovementStrategy;
import model.strategies.ShootingType;
import model.strategies.Shootless;
import util.Pair;

/**
 * 
 */
public class TankAI implements AI {

    @Override
    public Pair<MovementStrategy, ShootingType> decide(final double life) {
        final MovementStrategy ms = new ChaseTheTarget();
        final ShootingType st = new Shootless();

        return new Pair<MovementStrategy, ShootingType>(ms, st);
    }

}
