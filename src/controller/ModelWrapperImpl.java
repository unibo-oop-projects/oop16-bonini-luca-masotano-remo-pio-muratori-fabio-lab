package controller;

import model.hitbox.HitboxCircle;
import model.hitbox.HitboxRectangle;
import util.ProxyImageLoader.ImageID;

/**
 * 
 */
public class ModelWrapperImpl implements ModelWrapper {

    private final double x;
    private final double y;
    private final double width;
    private final double height;
    private final ImageID img;

    /**
     * @param circle
     *            object
     * @param img
     *            object's image
     */
    public ModelWrapperImpl(final HitboxCircle circle, final ImageID img) {

        this.x = circle.getX();
        this.y = circle.getY();
        this.width = circle.getRadius() * 2;
        this.height = circle.getRadius() * 2;
        this.img = img;
    }

    /**
     * @param rectangle
     *            object
     * @param img
     *            object's image
     */
    public ModelWrapperImpl(final HitboxRectangle rectangle, final ImageID img) {

        this.x = rectangle.getX();
        this.y = rectangle.getY();
        this.width = rectangle.getWidth();
        this.height = rectangle.getHeight();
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
    public ImageID getImg() {

        return img;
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
