package model.entities;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Represent all the types of enemy of the game and their properties.
 */
public enum EnemyType {

    /**
     * The types of enemy of the game.
     */
    TURRET(25, 0, 1, 3, 30, 20), TANK(42, 3, 1, 5, 45, 20), BOSS(54, 6, 2, 100, 10, 15);

    private static final List<EnemyType> VALUES = Collections.unmodifiableList(Arrays.asList(TURRET, TANK));
    private static final Random RANDOM = new Random();

    private final double radius;
    private final double steps;
    private final double damage;
    private final double life;
    private final double fireRate;
    private final double knockbackDelay;

    EnemyType(final double radius, final double steps, final double damage, final double life, final double fireRate,
            final double knockBackDelay) {
        this.radius = radius;
        this.steps = steps;
        this.damage = damage;
        this.life = life;
        this.fireRate = fireRate;
        this.knockbackDelay = knockBackDelay;
    }

    /**
     * 
     * @return The radius of the HitboxCircle of the enemy.
     */
    public double getRadius() {
        return this.radius;
    }

    /**
     * 
     * @return The number of steps performed during the movement. Represents the
     *         speed of this entity.
     */
    public double getSteps() {
        return this.steps;
    }

    /**
     * 
     * @return The damage made by this entity on collision with other entities.
     */
    public double getDamage() {
        return this.damage;
    }

    /**
     * 
     * @return The health of this enemy.
     */
    public double getLife() {
        return this.life;
    }

    /**
     * 
     * @return The fire rate of this enemy.
     */
    public double getFireRate() {
        return this.fireRate;
    }

    /**
     * 
     * @return The knockback delay of this enemy.
     */
    public double getKnockbackDelay() {
        return this.knockbackDelay;
    }

    /**
     * 
     * @return A random EnemyType value.
     */
    public static EnemyType getRandomEnemy() {
        return VALUES.get(RANDOM.nextInt(VALUES.size()));
    }

}