package model.entities;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum ItemType {

    HEART(2), HALF_HEART(1), RANGEUP(50), RANGEDOWN(-50), DAMAGEUP(1), DAMAGEDOWN(1), FIREUP(-5), FIREDOWN(5);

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
     * @return A random item type.
     */
    public static ItemType getRandomItem() {
        Collections.shuffle(l);
        return l.get(0);
    }

}
