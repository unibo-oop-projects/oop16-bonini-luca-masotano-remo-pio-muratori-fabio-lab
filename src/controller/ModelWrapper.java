package controller;

import util.ImageLoader.ImageID;

/**
 * Wraps an object and implements some utility methods.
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
     * @return the object's image ID.
     */
    ImageID getImg();

    /**
     * @return true if the object is a circle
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
