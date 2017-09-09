package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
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
    private static final double TANK_STEPS = 15;
    private static final double TANK_DAMAGE = 1;
    private static final double TANK_LIFE = 5;
    private static final int TANK_RATE = 20;
    private final Map<EnemyType, ShootingType> c = new HashMap<>();

    public Enemies(final GameModel gm) {
        c.put(EnemyType.TURRET, new ShootTheTarget(gm));
        c.put(EnemyType.TANK, new ShootTheTarget(gm));
    }

    /**
     * 
     * @param e
     *            The type of enemy you want.
     * @return The enemy associated with the EnemyType
     */
    public Enemy getEnemy(final EnemyType e) {
        switch (e) {
        case TURRET:
            return getTurret();
        case TANK:
            return getTank();
        default:
            return null;
        }
    }

    private Hitbox getRandomPosition() {
        final HitboxRectangle hr = StandardRoom.getRoomSpace();
        final Random r = new Random();
        return new Hitbox(hr.getX() + r.nextDouble() * hr.getWidth(), hr.getY() + r.nextDouble() * hr.getHeight());
    }

    /**
     * 
     * @return An enemy turret.
     */
    private Enemy getTurret() {
        final Hitbox position = getRandomPosition();
        return new Enemy(new HitboxCircle(position.getX(), position.getY(), TURRET_RADIUS), TURRET_STEPS, TURRET_DAMAGE,
                TURRET_LIFE, TURRET_RATE, c.get(EnemyType.TURRET), new Stactionary());
    }

    /**
     * 
     * @return An enemy tank.
     */
    private Enemy getTank() {
        final Hitbox position = getRandomPosition();
        return new Enemy(new HitboxCircle(position.getX(), position.getY(), TANK_RADIUS), TANK_STEPS, TANK_DAMAGE,
                TANK_LIFE, TANK_RATE, c.get(EnemyType.TANK), new Stactionary());
    }

}
