package model;

/**
 * The shape used to check collisions between entities. It's represented with a
 * set of pair of coordinates. Based on the order of insert, the set of
 * coordinate determines the hitbox of an entity.
 *
 */
public class Hitbox {
    private int x;
    private int y;

    public Hitbox(int x, int y) {
        changePosition(x, y);

    }

    public void changePosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public class HitboxCircle extends Hitbox {
        private final int radius;

        public HitboxCircle(int x, int y, int radius) {
            super(x, y);
            this.radius = radius;
        }

        public int getRadius() {
            return radius;
        }
    }

    public class HitboxRectangle extends Hitbox {
        private final int width;
        private final int height;

        public HitboxRectangle(int x, int y, int width, int height) {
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
}
