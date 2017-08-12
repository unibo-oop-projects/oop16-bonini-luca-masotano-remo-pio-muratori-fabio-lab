package model;

/**
 * The shape used to check collisions between entities. It's represented with a
 * set of pair of coordinates. Based on the order of insert, the set of
 * coordinate determines the hitbox of an entity.
 *
 */
public class Hitbox {
    private double x;
    private double y;

    public Hitbox(double x, double y) {
        changePosition(x, y);

    }

    public void changePosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
