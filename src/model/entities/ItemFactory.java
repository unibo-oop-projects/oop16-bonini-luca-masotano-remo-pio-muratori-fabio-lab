package model.entities;

import java.util.Optional;
import java.util.Random;

import model.hitbox.Hitbox;

/**
 * 
 * Defines all the necessary methods to constructs all the types of items.
 *
 */
public final class ItemFactory {

    private ItemFactory() {

    }

    /**
     * Constructs a new heart item.
     * 
     * @param h
     *            The Hitbox of the Item
     * @return The Item heart.
     */
    public static Item getHeartItem(final Hitbox h) {
        return new Item(h, ItemType.HEART.getValue(), ItemType.HEART, Property.LIFE);
    }

    /**
     * Constructs a new half heart item.
     * 
     * @param h
     *            The Hitbox of the Item
     * @return The Item half heart.
     */
    public static Item getHalfHeartItem(final Hitbox h) {
        return new Item(h, ItemType.HALF_HEART.getValue(), ItemType.HALF_HEART, Property.LIFE);
    }

    /**
     * Constructs a new damage up item.
     * 
     * @param h
     *            The Hitbox of the Item
     * @return The Item damage up.
     */
    public static Item getDamageUpItem(final Hitbox h) {
        return new Item(h, ItemType.DAMAGEUP.getValue(), ItemType.DAMAGEUP, Property.DAMAGE);
    }

    /**
     * Constructs a new damage down item.
     * 
     * @param h
     *            The Hitbox of the Item
     * @return The Item damage down.
     */
    public static Item getDamageDownItem(final Hitbox h) {
        return new Item(h, ItemType.DAMAGEDOWN.getValue(), ItemType.DAMAGEDOWN, Property.DAMAGE);
    }

    /**
     * Constructs a new range up item.
     * 
     * @param h
     *            The Hitbox of the Item
     * @return The Item range up.
     */
    public static Item getRangeUpItem(final Hitbox h) {
        return new Item(h, ItemType.RANGEUP.getValue(), ItemType.RANGEUP, Property.RANGE);
    }

    /**
     * Constructs a new range down item.
     * 
     * @param h
     *            The Hitbox of the Item
     * @return The Item range down.
     */
    public static Item getRangeDownItem(final Hitbox h) {
        return new Item(h, ItemType.RANGEDOWN.getValue(), ItemType.RANGEDOWN, Property.RANGE);
    }

    /**
     * Constructs a new fire rate up item.
     * 
     * @param h
     *            The Hitbox of the Item
     * @return The Item fire rate up.
     */
    public static Item getFireRateUpItem(final Hitbox h) {
        return new Item(h, ItemType.FIREUP.getValue(), ItemType.FIREUP, Property.RANGE);
    }

    /**
     * Constructs a new fire rate down item.
     * 
     * @param h
     *            The Hitbox of the Item.
     * @return The Item fire rate down.
     */
    public static Item getFireRateDownItem(final Hitbox h) {
        return new Item(h, ItemType.FIREDOWN.getValue(), ItemType.FIREDOWN, Property.RANGE);
    }

    /**
     * 
     * @param h
     *            The Hitbox where the item will spawn
     * @return The item dropped.
     */
    public static Optional<Item> randomItemDrop(final Hitbox h) {
        final Random r = new Random();
        final int prob = r.nextInt(5);

        if (prob > 2) {
            return Optional.empty();
        }

        final ItemType it = ItemType.getRandomItem();
        switch (it) {
        case HEART:
            return Optional.of(getHeartItem(h));
        case HALF_HEART:
            return Optional.of(getHalfHeartItem(h));
        case DAMAGEDOWN:
            return Optional.of(getDamageDownItem(h));
        case DAMAGEUP:
            return Optional.of(getDamageUpItem(h));
        case FIREDOWN:
            return Optional.of(getFireRateDownItem(h));
        case FIREUP:
            return Optional.of(getFireRateUpItem(h));
        case RANGEDOWN:
            return Optional.of(getRangeDownItem(h));
        case RANGEUP:
            return Optional.of(getRangeUpItem(h));
        default:
            return Optional.empty();
        }
    }

}
