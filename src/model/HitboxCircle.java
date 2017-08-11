package model;

public final class HitboxCircle extends Hitbox {
    private final int radius;

    public HitboxCircle(int x, int y, int radius) {
        super(x, y);
        this.radius = radius;
    }

    public int getRadius() {
        return radius;
    }
}
