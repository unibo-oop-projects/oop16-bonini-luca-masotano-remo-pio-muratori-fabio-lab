package model.strategies;

import model.utils.Collisions;
import model.utils.ModelVariables;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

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
        /* res = false; */
        final Collection<Direction> c /*= new ArrayList<>(Arrays.asList(Direction.values()))*/ = new ArrayList<>();
        ModelVariables.getEnemies().forEach(t -> {
            if (!t.getHitbox().equals(h) || t.getHitbox().getX() != h.getX()) {
                c.addAll(Collisions.entityCollision(t.getHitbox(), h));
                System.out.println("Collisione");
                System.out.println(!t.getHitbox().equals(h));
            }

        });
        c.addAll(Collisions.entityCollision(ModelVariables.getPlayerPosition(), h));

        if (this.limitChangeRate <= 0 || Collisions.checkBoundaryCollision(h)
                || !c.isEmpty()) {
            final List<Direction> d = Direction.getRandomDirections();
            d.removeAll(c);

            bm = new BulletMovement(d.get(0).getAngle());
            this.limitChangeRate = changeRate;
        } else {
            this.limitChangeRate -= delta;
        }

        return bm.movement(h, steps, delta);

    }

}
