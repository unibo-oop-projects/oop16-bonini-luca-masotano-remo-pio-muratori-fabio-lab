package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

import javafx.geometry.Point2D;

/**
 * The shape used to check collisions between entities. It's represented with a
 * set of pair of coordinates. Based on the order of insert, the set of
 * coordinate determines the hitbox of an entity.
 *
 */
public final class Hitbox {
    private List<Point2D> c;

    /**
     * 
     * @param c
     *            A collection of points
     */
    public Hitbox(final List<Point2D> c) {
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
     * @return The coordinate x of the first point of the Hitbox
     */
    public int getOriginX() {
        return (int) c.get(0).getX();
    }

    /**
     * 
     * @return The coordinate y of the first point of the Hitbox
     */
    public int getOriginY() {
        return (int) c.get(0).getY();
    }

    /**
     * Set the new position of the entire Hitbox, which is moved to the new
     * location.
     * 
     * @param x
     *            the new coordinates X of the first point.
     * @param y
     *            the new coordinates Y of the first point.
     */
    public void setOrigin(final int x, final int y) {
        final double px = x - this.getOriginX();
        final double py = y - this.getOriginY();
        final List<Point2D> nc = new ArrayList<Point2D>();
        c.forEach(t -> {
            nc.add(t.add(new Point2D(px, py)));
            System.out.println(t.getX() + " - " + t.getY());
        });
        c = nc;
    }

    /**
     * 
     * Build an Hitbox.
     *
     */
    public static class Builder {
        private final List<Point2D> c;

        /**
         * The Builder's constructor initialize a collection of Point.
         */
        public Builder() {
            c = new ArrayList<Point2D>();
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
