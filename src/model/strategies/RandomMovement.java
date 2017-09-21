package model.strategies;

import model.utils.Collisions;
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

    /**
     * 
     * @param changeRate The change rate
     */
    public RandomMovement(final double changeRate) {
        this.changeRate = changeRate;
        this.limitChangeRate = 0;
    }

    @Override
    public Hitbox movement(final HitboxCircle h, final double steps, final double delta) {
        if (this.limitChangeRate <= 0 || Collisions.checkBoundaryCollision(h)) {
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
