package controller;

import javafx.scene.paint.Color;

/**
 * Wrap an object and turn it into a shape.
 */
public interface ModelWrapper {

    /**
     * @return the object's X position
     */
    double getX();

    /**
     * @return the object's Y position
     */
    double getY();

    /**
     * @return the object's sprite.
     */
    Color getSprite();

    /**
     * @return if the object is a circle
     */
    boolean isCircle();

    /**
     * @return the object's height
     */
    double getHeight();

    /**
     * @return the object's width
     */
    double getWidth();

}
