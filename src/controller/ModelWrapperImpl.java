package controller;

import javafx.scene.paint.Color;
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
    private final Color sprite;
    private final boolean circle;

    /**
     * @param circle
     *            object
     * @param cl
     *            object's color
     */
    public ModelWrapperImpl(final HitboxCircle circle, final Color cl) {

        this.x = circle.getX();
        this.y = circle.getY();
        this.width = circle.getRadius() * 2;
        this.height = circle.getRadius() * 2;
        this.circle = true;
        this.sprite = cl;
    }

    /**
     * @param rectangle
     *            object
     * @param cl
     *            object's color
     */
    public ModelWrapperImpl(final HitboxRectangle rectangle, final Color cl) {

        this.x = rectangle.getX();
        this.y = rectangle.getY();
        this.width = rectangle.getWidth();
        this.height = rectangle.getHeight();
        this.circle = false;
        this.sprite = cl;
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
    public Color getSprite() {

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
