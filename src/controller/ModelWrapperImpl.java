package controller;

import model.HitboxCircle;
import model.HitboxRectangle;

/**
 * 
 */
public class ModelWrapperImpl implements ModelWrapper {

    private final double x;
    private final double y;
    private final double width;
    private final double height;
    private double sprite;
    private final boolean circle;

    /**
     * @param circle
     *            object
     */
    public ModelWrapperImpl(final HitboxCircle circle) {

        this.x = circle.getX();
        this.y = circle.getY();
        this.width = circle.getRadius() * 2;
        this.height = circle.getRadius() * 2;
        this.circle = true;
    }

    /**
     * @param rectangle
     *            object
     */
    public ModelWrapperImpl(final HitboxRectangle rectangle) {

        this.x = rectangle.getX();
        this.y = rectangle.getY();
        this.width = rectangle.getWidth();
        this.height = rectangle.getHeight();
        this.circle = false;
    }

    @Override
    public double getX() {

        return x;
    }

    @Override
    public double getY() {

        return y;
    }

    @Override
    public double getSprite() {

        return sprite;
    }

    @Override
    public boolean isCircle() {

        return circle;
    }

    @Override
    public double getHeight() {

        return height;
    }

    @Override
    public double getWidth() {

        return width;
    }

}
