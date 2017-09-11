package model.strategies;

import model.Collisions;
import model.Direction;
import model.GameModel;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

public class RandomMovement implements MovementStrategy {

    /**
     * 
     */
    private static final long serialVersionUID = 3266448977818691855L;
    private BulletMovement bm;
    private final double changeRate;
    private double limitChangeRate;

    public RandomMovement(final double changeRate) {
        this.changeRate = changeRate;
        this.limitChangeRate = 0;
    }

    @Override
    public Hitbox movement(HitboxCircle h, double steps, double delta) {
        if (this.limitChangeRate <= 0 || Collisions.checkBoundaryCollision(h)) {
            Direction d = Direction.getRandomDirections().get(0);
            bm = new BulletMovement(Direction.getAngle(d));
            this.limitChangeRate = changeRate;
            return bm.movement(h, steps, delta);
        } else {
            this.limitChangeRate-=delta;
            return bm.movement(h, steps, delta);
        }

    }

}
