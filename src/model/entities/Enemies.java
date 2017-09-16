package model.entities;

import java.util.HashMap;
import java.util.Random;

import model.GameModel;
import model.ai.BossAI;
import model.ai.StandardAI;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;
import model.hitbox.HitboxRectangle;
import model.map.StandardRoom;
import model.strategies.RandomMovement;
import model.strategies.ShootCross;
import model.strategies.ShootRotatingCross;
import model.strategies.ShootTheTarget;
import model.strategies.Stactionary;

import java.util.Map;

/**
 * 
 * Contains all the type of enemies.
 *
 */
public final class Enemies {

    private static final double TURRET_RADIUS = 25;
    private static final double TURRET_STEPS = 0;
    private static final double TURRET_DAMAGE = 1;
    private static final double TURRET_LIFE = 3;
    private static final int TURRET_RATE = 30;
    private static final double TANK_RADIUS = 42;
    private static final double TANK_STEPS = 3;
    private static final double TANK_DAMAGE = 1;
    private static final double TANK_LIFE = 5;
    private static final int TANK_RATE = 45;
    private static final double BOSS_RADIUS = 54;
    private static final double BOSS_STEPS = 6;
    private static final double BOSS_DAMAGE = 2;
    private static final double BOSS_LIFE = 50;
    private static final int BOSS_RATE = 25;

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
        case BOSS:
            return getFinalBoss();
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
    private static Enemy getTurret() {
        final Hitbox position = getRandomPosition();
        return new Enemy(new HitboxCircle(position.getX(), position.getY(), TURRET_RADIUS), TURRET_STEPS, TURRET_DAMAGE,
                TURRET_LIFE, new StandardAI(new Stactionary(), new ShootTheTarget(TURRET_RATE)));
    }

    /**
     * 
     * @return An enemy tank.
     */
    private static Enemy getTank() {
        final Hitbox position = getRandomPosition();
        return new Enemy(new HitboxCircle(position.getX(), position.getY(), TANK_RADIUS), TANK_STEPS, TANK_DAMAGE,
                TANK_LIFE, new StandardAI(new RandomMovement(90), new ShootCross(TANK_RATE)));
    }

    /**
     * 
     * @return The final boss.
     */
    private static Enemy getFinalBoss() {
        final Hitbox position = getRandomPosition();
        return new Enemy(new HitboxCircle(position.getX(), position.getY(), BOSS_RADIUS), BOSS_STEPS, BOSS_DAMAGE,
                BOSS_LIFE, new BossAI(new RandomMovement(90), new ShootRotatingCross(BOSS_RATE)));
    }

}
