package model.entities;

public enum BulletType {

    BULLET_PLAYER(1, 800, 11), BULLET_TURRET(1, 800, 8), BULLET_TANK(1, 800, 6), BULLET_BOSS(2, 1000, 10);

    private final double damage;
    private final double range;
    private final double steps;

    BulletType(final double damage, final double range, final double steps) {
        this.damage = damage;
        this.range = range;
        this.steps = steps;
    }

    public double getDamage() {
        return damage;
    }

    public double getRange() {
        return range;
    }

    public double getSteps() {
        return steps;
    }
}
