package model;

public class HitboxRectangle extends Hitbox {
    private final double width;
    private final double height;

    public HitboxRectangle(final double x, final double y, final double width, final double height) {
        super(x, y);
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
