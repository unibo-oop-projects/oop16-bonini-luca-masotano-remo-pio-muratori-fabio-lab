package model.hitbox;

/**
 * 
 * The HitboxRectangle class defines a rectangle with the specified size and location.
 * This shape is used for collisions between entities.
 *
 */
public class HitboxRectangle extends Hitbox {
    /**
     * 
     */
    private static final long serialVersionUID = 6356810226686006288L;
    private final double width;
    private final double height;

    /**
     * 
     * @param x
     *            The x coordinate of the upper-left corner of the rectangle.
     * @param y
     *            The y coordinate of the upper-left corner of the rectangle.
     * @param width The width of the rectangle.
     * @param height The height of the rectangle.
     */
    public HitboxRectangle(final double x, final double y, final double width, final double height) {
        super(x, y);
        this.width = width;
        this.height = height;
    }

    /**
     * Getter.
     * 
     * @return The width of the rectangle.
     */
    public double getWidth() {
        return width;
    }

    /**
     * 
     * @return The height of the rectangle.
     */
    public double getHeight() {
        return height;
    }
}
