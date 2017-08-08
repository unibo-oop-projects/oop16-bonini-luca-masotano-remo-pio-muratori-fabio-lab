package controller;

/**
 * Wrap an object and turn it into a shape.
 */
public interface ModelWrapper {

    /**
     * @return the X position
     */
    int getX();

    /**
     * @return the Y position
     */
    int getY();

    /**
     * Returns the object's sprite.
     */
    void getSprite();

}
