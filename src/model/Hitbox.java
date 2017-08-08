package model;

import java.util.Collection;
import java.util.HashSet;

import javafx.geometry.Point2D;

/**
 * The shape used to check collisions between entities. It's represented with a
 * set of pair of coordinates. Based on the order of insert, the set of
 * coordinate determines the hitbox of an entity.
 *
 */
public final class Hitbox {
    private final Collection<Point2D> c;

    /**
     * 
     * @param c
     *            A collection of points
     */
    public Hitbox(final Collection<Point2D> c) {
        this.c = c;
    }

    /*
     * /**
     * 
     * @param x The coordinate x
     * 
     * @param y The coordinate y
     */
    /*
     * private void add(final int x, final int y) { c.add(new Point2D(x, y)); }
     */

    /**
     * 
     * @return The Hitbox object itself.
     */
    public Collection<Point2D> getCollectionOfPoints() {
        return c;
    }

    /**
     * 
     * Build an Hitbox.
     *
     */
    public static class Builder {
        private final Collection<Point2D> c;

        /**
         * The Builder's constructor initialize a collection of Point.
         */
        public Builder() {
            c = new HashSet<Point2D>();
        }

        /**
         * 
         * @param x
         *            The coordinate x
         * @param y
         *            The coordinate y
         * @return itself.
         */
        public Builder add(final int x, final int y) {
            c.add(new Point2D(x, y));
            return this;
        }

        /**
         * 
         * @return The Hitbox object itself.
         */
        public Hitbox build() {
            return new Hitbox(c);
        }
    }
}
