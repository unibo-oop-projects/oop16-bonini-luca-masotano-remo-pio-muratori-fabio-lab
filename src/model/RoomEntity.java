package model;

/**
 * 
 * Base abstract class that defines the basic methods for all subclasses.
 *
 */
public abstract class RoomEntity<T extends Hitbox> implements Entity {

    /*private int x;
    private int y;*/
    private double direction;
    private T h;

    @Override
    public double getX() {
        return h.getX();
    }

    @Override
    public double getY() {
        return h.getY();
    }

    @Override
    public double getDirection() {
        return direction;
    }

    @Override
    public Hitbox getHitbox() {
        // TODO Auto-generated method stub
        return h;
    }

    /**
     * Set the value of the coordinate X.
     * 
     * @param x
     *            The new value of the coordinate x
     */
    /*protected void setX(final int x) {
        this.x = x;
    }*/

    /**
     * Set the value of the coordinate Y.
     * 
     * @param y
     *            The new value of the coordinate y
     */
    /*protected void setY(final int y) {
        this.y = y;
    }*/

    /**
     * Set the direction.
     * 
     * @param direction
     *            The new value of the direction
     */
    protected void setDirection(final double direction) {
        this.direction = direction;
    }

    /**
     * Set the direction.
     * 
     * @param h
     *            The new Hitbox of this entity.
     */
    protected void setHitbox(final T h) {
        this.h = h;
    }
}
