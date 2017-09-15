package model.ai;

import model.strategies.MovementStrategy;
import model.strategies.ShootTheTarget;
import model.strategies.ShootingType;
import model.strategies.Stactionary;
import util.Pair;

/**
 * 
 */
public class TurretAI implements AI {

    @Override
    public Pair<MovementStrategy, ShootingType> decide(final double life) {
        final MovementStrategy ms = new Stactionary();
        final ShootingType st = new ShootTheTarget(30);

        return new Pair<MovementStrategy, ShootingType>(ms, st);
    }

}
