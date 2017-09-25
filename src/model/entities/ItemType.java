package model.entities;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 
 * Defines all the types of items that modify a certain property of a character.
 *
 */
public enum ItemType {

    /**
     * The full heart item.
     */
    HEART(2, Property.LIFE),

    /**
     * The half heart item.
     */
    HALF_HEART(1, Property.LIFE),

    /**
     * The range up items.
     */
    RANGEUP(50, Property.RANGE),

    /**
     * The range down item.
     */
    RANGEDOWN(-50, Property.RANGE),

    /**
     * The damage up item.
     */
    DAMAGEUP(1, Property.DAMAGE),

    /**
     * The damage down item.
     */
    DAMAGEDOWN(1, Property.DAMAGE),

    /**
     * The fire rate up item.
     */
    FIREUP(-5, Property.FIRERATE),

    /**
     * The fire rate down item.
     */
    FIREDOWN(5, Property.FIRERATE);

    private static List<ItemType> l = Arrays.asList(values());
    private double value;
    private Property p;

    ItemType(final double value, final Property p) {
        this.value = value;
        this.p = p;
    }

    /**
     * Getter.
     * 
     * @return The value contained in this Item.
     */
    public double getValue() {
        return this.value;
    }

    /**
     * Get the property modified by this item.
     * 
     * @return The property.
     */
    public Property getProperty() {
        return this.p;
    }

    /**
     * Getter.
     * 
     * @return A random item type.
     */
    public static ItemType getRandomItem() {
        Collections.shuffle(l);
        return l.get(0);
    }

}
