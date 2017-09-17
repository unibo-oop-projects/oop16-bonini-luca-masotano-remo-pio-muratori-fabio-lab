package model.entities;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public enum EnemyType {

    TURRET(25, 0, 1, 3, 30), TANK(42, 3, 1, 5, 45), BOSS(54, 6, 2, 50, 25);

    private static final List<EnemyType> VALUES = Collections.unmodifiableList(Arrays.asList(TURRET, TANK));
    private static final Random RANDOM = new Random();

    public static EnemyType getRandomEnemy() {
        return VALUES.get(RANDOM.nextInt(VALUES.size()));
    }

    private final double radius;
    private final double steps;
    private final double damage;
    private final double life;
    private final double fireRate;

    private EnemyType(double radius, double steps, double damage, double life, double fireRate) {
        this.radius = radius;
        this.steps = steps;
        this.damage = damage;
        this.life = life;
        this.fireRate = fireRate;
    }

    public double getRadius() {
        return this.radius;
    }

    public double getSteps() {
        return this.radius;
    }

    public double getDamage() {
        return this.radius;
    }

    public double getLife() {
        return this.radius;
    }

    public double getFireRate() {
        return this.radius;
    }

}