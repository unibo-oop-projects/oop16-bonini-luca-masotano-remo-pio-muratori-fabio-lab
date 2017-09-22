package model.strategies;

import model.utils.Collisions;
import model.utils.ModelVariables;

import model.Direction;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

/**
 * 
 * Defines a random movement strategy. This class change the direction chosen at
 * the rate given as parameter in the constructor.
 *
 */
public class RandomMovement implements MovementStrategy {

    /**
     * 
     */
    private static final long serialVersionUID = 3266448977818691855L;
    private BulletMovement bm;
    private final double changeRate;
    private double limitChangeRate;
    private boolean res = false;

    /**
     * 
     * @param changeRate
     *            The change rate
     */
    public RandomMovement(final double changeRate) {
        this.changeRate = changeRate;
        this.limitChangeRate = 0;
    }

    @Override
    public Hitbox movement(final HitboxCircle h, final double steps, final double delta) {
        res = false;
        ModelVariables.getEnemies().forEach(t -> {
            if (!Collisions.entityCollision(h, t.getHitbox()).isEmpty() && !t.getHitbox().equals(h) && !res) {
                res = true;
            }
        });
        if (!res) {
            res = !Collisions.entityCollision(h, ModelVariables.getPlayerPosition()).isEmpty();
        }
        if (this.limitChangeRate <= 0 || Collisions.checkBoundaryCollision(h) || res) {
            final Direction d = Direction.getRandomDirections().get(0);
            bm = new BulletMovement(d.getAngle());
            this.limitChangeRate = changeRate;
            return bm.movement(h, steps, delta);
        } else {
            this.limitChangeRate -= delta;
            return bm.movement(h, steps, delta);
        }

    }

}
