package controller;

/**
 * Wrap an object and turn it into a shape.
 */
public interface ModelWrapper {

    /**
     * @return the X position
     */
    double getX();

    /**
     * @return the Y position
     */
    double getY();

    /**
     * @return the object's sprite.
     */
    double getSprite();

}
