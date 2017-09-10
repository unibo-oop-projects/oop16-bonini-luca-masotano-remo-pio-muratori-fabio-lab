package model.hitbox;

public class HitboxCircle extends Hitbox {
    /**
     * 
     */
    private static final long serialVersionUID = 1059092100874741852L;
    private final double radius;

    public HitboxCircle(double x, double y, double radius) {
        super(x, y);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }
}
