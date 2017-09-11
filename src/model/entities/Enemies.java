package model.entities;

import java.util.HashMap;
import java.util.Random;

import model.GameModel;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;
import model.hitbox.HitboxRectangle;
import model.map.StandardRoom;
import model.strategies.RandomMovement;
import model.strategies.ShootCross;
import model.strategies.ShootTheTarget;
import model.strategies.Stactionary;

import java.util.Map;

/**
 * 
 * Contains all the type of enemies.
 *
 */
public final class Enemies {

    private static final double TURRET_RADIUS = 30;
    private static final double TURRET_STEPS = 0;
    private static final double TURRET_DAMAGE = 1;
    private static final double TURRET_LIFE = 3;
    private static final int TURRET_RATE = 25;
    private static final double TANK_RADIUS = 50;
    private static final double TANK_STEPS = 5;
    private static final double TANK_DAMAGE = 1;
    private static final double TANK_LIFE = 5;
    private static final int TANK_RATE = 20;

    private Enemies() {
    }

    /**
     * 
     * @param e
     *            The type of enemy you want.
     * @return The enemy associated with the EnemyType
     */
    public static Enemy getEnemy(final EnemyType e, final GameModel gm) {
        switch (e) {
        case TURRET:
            return getTurret(gm);
        case TANK:
            return getTank(gm);
        default:
            return null;
        }
    }

    private static Hitbox getRandomPosition() {
        final HitboxRectangle hr = StandardRoom.getRoomSpace();
        final Random r = new Random();
        return new Hitbox(hr.getX() + r.nextDouble() * hr.getWidth(), hr.getY() + r.nextDouble() * hr.getHeight());
    }

    /**
     * 
     * @return An enemy turret.
     */
    private static Enemy getTurret(final GameModel gm) {
        final Hitbox position = getRandomPosition();
        return new Enemy(new HitboxCircle(position.getX(), position.getY(), TURRET_RADIUS), TURRET_STEPS, TURRET_DAMAGE,
                TURRET_LIFE, new ShootTheTarget(gm, TURRET_RATE), new Stactionary());
    }

    /**
     * 
     * @return An enemy tank.
     */
    private static Enemy getTank(final GameModel gm) {
        final Hitbox position = getRandomPosition();
        return new Enemy(new HitboxCircle(position.getX(), position.getY(), TANK_RADIUS), TANK_STEPS, TANK_DAMAGE,
                TANK_LIFE, new ShootCross(TANK_RATE), new RandomMovement(90));
    }

}
