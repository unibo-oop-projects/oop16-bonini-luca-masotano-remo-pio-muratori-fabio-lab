package model.hitbox;

public class HitboxRectangle extends Hitbox {
    /**
     * 
     */
    private static final long serialVersionUID = 6356810226686006288L;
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
