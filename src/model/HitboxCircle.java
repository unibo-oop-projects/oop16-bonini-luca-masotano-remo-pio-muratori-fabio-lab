package model;

public final class HitboxCircle extends Hitbox {
    private final double radius;

    public HitboxCircle(double x, double y, double radius) {
        super(x, y);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }
}
