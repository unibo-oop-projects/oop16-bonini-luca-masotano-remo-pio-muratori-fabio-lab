package model.ai;

import model.strategies.MovementStrategy;
import model.strategies.ShootingType;
import util.Pair;

/**
 * 
 */
public interface AI {

    /**
     * @param life
     *            character's health points
     * @return a pair of Movement Strategy and Shooting Type
     */
    Pair<MovementStrategy, ShootingType> decide(double life);

}
