package model;

import java.util.Collection;

/**
 * 
 * Represents all the types of enemy.
 *
 */
public class Enemy extends Character {

    public Enemy(final double x, final double y, final double width, final double height, final double steps) {
        super.setHitbox(HitboxStaticFactory.getRectangularHitbox(x, y, width, height));
        super.setSteps(steps);
        super.setDirection(0);
    }

    @Override
    public Collection<Bullet> shoot() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void move() {
        // TODO Auto-generated method stub

    }

}
