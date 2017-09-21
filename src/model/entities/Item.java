package model.entities;

import model.hitbox.Hitbox;
import model.hitbox.HitboxRectangle;

/**
 * 
 * Defines all the items of the game.
 *
 */
public class Item implements Entity<HitboxRectangle> {

    /**
     * 
     */
    private static final long serialVersionUID = 4717550341812112444L;
    private static final double WIDTH = 40;
    private static final double HEIGHT = 40;
    private final HitboxRectangle h;
    private final double value;
    private final ItemType i;
    private final Property p;

    /**
     * Constructs a new Pickup.
     * 
     * @param h
     *            The HitboxRectangle of the pickup
     * @param value
     *            The value stored in this pickup.
     * @param item
     *            Defines which type of item this pickup is.
     * @param property
     *            Defines the property modified by this pickup.
     */
    public Item(final Hitbox h, final double value, final ItemType item, final Property property) {
        this.h = new HitboxRectangle(h.getX(), h.getY(), WIDTH, HEIGHT);
        this.value = value;
        this.i = item;
        this.p = property;
    }

    /**
     * Getter.
     * 
     * @return The value stored in this pickup.
     */
    public double getValue() {
        return this.value;
    }

    /**
     * Getter.
     * 
     * @return The type of item of this pickup.
     */
    public ItemType getItem() {
        return this.i;
    }

    /**
     * Getter.
     * 
     * @return The property modified by this pickup.
     */
    public Property getProperty() {
        return this.p;
    }

    @Override
    public HitboxRectangle getHitbox() {
        return this.h;
    }

}
