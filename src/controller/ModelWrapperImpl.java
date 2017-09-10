package controller;

import model.hitbox.HitboxCircle;
import model.hitbox.HitboxRectangle;

/**
 * 
 */
public class ModelWrapperImpl implements ModelWrapper {

    private final double x;
    private final double y;
    private final double width;
    private final double height;
    private final String img;
    private final boolean circle;

    /**
     * @param circle
     *            object
     * @param img
     *            object's image
     */
    public ModelWrapperImpl(final HitboxCircle circle, final String img) {

        this.x = circle.getX();
        this.y = circle.getY();
        this.width = circle.getRadius() * 2;
        this.height = circle.getRadius() * 2;
        this.circle = true;
        this.img = img;
    }

    /**
     * @param rectangle
     *            object
     * @param img
     *            object's image
     */
    public ModelWrapperImpl(final HitboxRectangle rectangle, final String img) {

        this.x = rectangle.getX();
        this.y = rectangle.getY();
        this.width = rectangle.getWidth();
        this.height = rectangle.getHeight();
        this.circle = false;
        this.img = img;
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
    public String getImg() {

        return img;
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
