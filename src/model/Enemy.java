package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/**
 * 
 * Represents all the types of enemy.
 *
 */
public class Enemy extends Character {

    MovementStrategy ms = new Stactionary();

    public Enemy(HitboxCircle c, double steps, double damage, double life) {
        super.setHitbox(c);
        super.setSteps(steps);
    }

    @Override
    public Collection<Bullet> shoot() {
        final HitboxCircle c = GameModel.getGameModel().getPlayer().getHitbox();
        final double angle = Math.toDegrees(Math.atan2(c.getX() - super.getHitbox().getX(),-( c.getY() - super.getHitbox().getY())));
        return new ArrayList<>(Arrays.asList(
                new Bullet(new HitboxCircle(super.getHitbox().getX(), super.getHitbox().getY(), 10), 5, angle)));
    }

    @Override
    public void move() {
        // TODO Auto-generated method stub
        ms.movement(super.getHitbox(), super.getSteps(), 0);
    }

}
