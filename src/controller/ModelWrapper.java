package controller;

import util.ImageLoaderProxy.ImageID;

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
     * @return if the object is a circle returns true otherwise false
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
