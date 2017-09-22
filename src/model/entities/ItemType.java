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
    HEART(2),

    /**
     * The half heart item.
     */
    HALF_HEART(1),

    /**
     * The range up items.
     */
    RANGEUP(50),

    /**
     * The range down item.
     */
    RANGEDOWN(-50),

    /**
     * The damage up item.
     */
    DAMAGEUP(1),

    /**
     * The damage down item.
     */
    DAMAGEDOWN(1),

    /**
     * The fire rate up item.
     */
    FIREUP(-5),

    /**
     * The fire rate down item.
     */
    FIREDOWN(5);

    private static List<ItemType> l = Arrays.asList(values());
    private double value;

    ItemType(final double value) {
        this.value = value;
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
     * Getter.
     * 
     * @return A random item type.
     */
    public static ItemType getRandomItem() {
        Collections.shuffle(l);
        return l.get(0);
    }

}
