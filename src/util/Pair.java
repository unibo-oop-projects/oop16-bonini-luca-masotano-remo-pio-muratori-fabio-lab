package util;

/**
 * Provides a representation of a pair of two variables as one element.
 * @param <X>
 *      the X type of an element
 * @param <Y>
 *      the Y type of an element
 */
public class Pair<X, Y> {

    private X x;
    private Y y;

    /**
     * Constructor of class Pair<X, Y>.
     * 
     * @param x
     *          the X type element
     * @param y
     *          the Y type element
     */
    public Pair(final X x, final Y y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Getter of the X type element.
     * @return
     *          the X type element
     */
    public X getX() {
        return x;
    }

    /**
     * Setter of the X type element.
     * @param x
     *          the X type element
     */
    public void setX(final X x) {
        this.x = x;
    }

    /**
     * Getter of the Y type element.
     * @return
     *          the Y type element
     */
    public Y getY() {
        return y;
    }

    /**
     * Setter of the Y type element.
     * @param y
     *          the Y type element
     */
    public void setY(final Y y) {
        this.y = y;
    }
}
