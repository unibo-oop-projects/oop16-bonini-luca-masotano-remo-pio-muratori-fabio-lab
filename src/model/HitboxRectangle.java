package model;

public class HitboxRectangle extends Hitbox {
    private final int width;
    private final int height;

    private HitboxRectangle(final int x, final int y, final int width, final int height) {
        super(x, y);
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
