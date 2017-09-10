package model.hitbox;

import java.io.Serializable;
import java.util.Objects;

/**
 * The shape used to check collisions between entities. It's represented with a
 * set of pair of coordinates. Based on the order of insert, the set of
 * coordinate determines the hitbox of an entity.
 *
 */
public class Hitbox implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 4280161680607338579L;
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

    @Override
    public String toString() {
        return new String("(" + this.x + "," + this.y + ")");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Hitbox other = (Hitbox) obj;
        return Double.doubleToLongBits(y) == Double.doubleToLongBits(other.y)
                && Double.doubleToLongBits(x) == Double.doubleToLongBits(other.x);
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp;
        temp = Double.doubleToLongBits(x);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(y);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }
}
