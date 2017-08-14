package controller;

import model.MovableEntity;

/**
 * 
 */
public class ModelWrapperImpl implements ModelWrapper {

    private double x;
    private double y;
    private double sprite;

    /**
     * @param me
     *            represents a MovableEntity
     */
    public ModelWrapperImpl(final MovableEntity me) {

        this.x = me.getHitbox().getX();
        this.y = me.getHitbox().getY();
        this.sprite = me.getHitbox().getRadius();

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

}
