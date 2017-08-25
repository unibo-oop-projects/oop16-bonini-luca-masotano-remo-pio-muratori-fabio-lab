package model;

import java.util.Random;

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
    private static Hitbox position;

    private Enemies() {

    }

    /**
     * 
     * @param e
     *            The type of enemy you want.
     * @return The enemy associated with the EnemyType
     */
    public static Enemy getEnemy(final EnemyType e) {
        switch (e) {
        case TURRET:
            return getTurret();
        case TANK:
            return getTank();
        default:
            return null;
        }
    }

    private static void setPosition() {
        final HitboxRectangle hr = StandardRoom.getRoomSpace();
        final Random r = new Random();
        position = new Hitbox(hr.getX() + r.nextDouble() * hr.getWidth(), hr.getY() + r.nextDouble() * hr.getHeight());
    }

    /**
     * 
     * @return An enemy turret.
     */
    public static Enemy getTurret() {
        setPosition();
        return new Enemy(new HitboxCircle(position.getX(), position.getY(), TURRET_RADIUS), TURRET_STEPS, TURRET_DAMAGE,
                TURRET_LIFE, TURRET_RATE);
    }

    /**
     * 
     * @return An enemy tank.
     */
    public static Enemy getTank() {
        setPosition();
        return new Enemy(new HitboxCircle(position.getX(), position.getY(), TANK_RADIUS), TANK_STEPS, TANK_DAMAGE,
                TANK_LIFE, TANK_RATE);
    }

}
