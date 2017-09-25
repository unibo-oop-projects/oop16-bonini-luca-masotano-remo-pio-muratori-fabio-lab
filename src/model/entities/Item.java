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
    private final ItemType i;

    /**
     * Constructs a new Pickup.
     * 
     * @param h
     *            The HitboxRectangle of the pickup.
     * @param item
     *            Defines which type of item this pickup is.
     */
    public Item(final Hitbox h, final ItemType item) {
        this.h = new HitboxRectangle(h.getX(), h.getY(), WIDTH, HEIGHT);
        this.i = item;
    }

    /**
     * Getter.
     * 
     * @return The value stored in this pickup.
     */
    public double getValue() {
        return this.i.getValue();
    }

    /**
     * Getter.
     * 
     * @return The type of item of this pickup.
     */
    public ItemType getItemType() {
        return this.i;
    }

    @Override
    public HitboxRectangle getHitbox() {
        return this.h;
    }

}
