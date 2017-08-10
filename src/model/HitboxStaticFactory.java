package model;

/**
 * 
 * Create all the type of Hitbox needed in game.
 *
 */
public final class HitboxStaticFactory {

    private HitboxStaticFactory() {

    }

    /**
     * @param x
     *            The coordinate x
     * @param y
     *            The coordinate y
     * @param width
     *            The width of the Hitbox
     * @param height
     *            The Height of the Hitbox
     * 
     * @return A rectangular Hitbox
     */
    public static Hitbox getRectangularHitbox(final double x, final double y, final double width, final double height) {

        return new Hitbox.Builder().add(x, y).add(x + width, y).add(x + width, y + height).add(x, y + height).build();
    }

}
