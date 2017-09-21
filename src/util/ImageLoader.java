package util;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import javafx.scene.image.Image;

/**
 * Class used to provide images and internaly keep them for future uses.
 */
public final class ImageLoader {

    private static ImageLoader singleton;
    private Map<ImageID, Image> loadedImages;

    private ImageLoader() { 
        this.loadedImages = new HashMap<>();
    }

    /**
     * Getter of the singleton of this class.
     * 
     * @return
     *          an ImageLoader object 
     */
    public static ImageLoader get() {
        if (Objects.isNull(singleton)) {
            singleton = new ImageLoader();
        }
        return singleton;
    }

    /**
     * Getter of an Image object.
     * 
     * @param identifier
     *          the Image identifier used in the ImageID enum to identify a specific image
     * @return
     *          the Image object relative to it's identifier contained in the ImageID enum
     */
    public Image getImage(final ImageID identifier) {
        if (!loadedImages.containsKey(identifier)) {
            loadedImages.put(identifier, new Image(this.getClass().getResourceAsStream("/images/" + identifier.getImageName())));
        }
        return loadedImages.get(identifier);
    }

    /**
     * Identifier of a single image, used to decouple image name from it's utilization in "external" code.
     */
    public enum ImageID {
        HORIZONTAL_WALL("wallhorizontal.png"),
        VERTICAL_WALL("wallvertical.png"),
        WEST_WALL("wallvertical.png"),
        NORTH_DOOR("doorup.png"),
        SOUTH_DOOR("doordown.png"),
        EAST_DOOR("doorright.png"),
        WEST_DOOR("doorleft.png"),
        NORTH_DOOR_OPEN("doorupopen.png"),
        SOUTH_DOOR_OPEN("doordownopen.png"),
        EAST_DOOR_OPEN("doorrightopen.png"),
        WEST_DOOR_OPEN("doorleftopen.png"),
        PLAYER("player.png"),
        PLAYER2("player2.png"),
        ENEMY_SOLDIER("enemy.png"),
        ENEMY_TANK("enemy.png"),
        BOSS("boss.png"),
        BULLET("bullet.png"),
        BULLET_ENEMY("bulletenemy.png"),
        FULL_HEART("fullheart.png"),
        HALF_HEART("halfheart.png"),
        EMPTY_HEARTH("emptyheart.png"),
        MAP_BACKGROUND("mapborder.png"),
        UNCHECKED_ROOM("room.png"),
        CHECKED_ROOM("visitedroom.png"),
        CURRENT_ROOM("selectedroom.png"),
        FLOOR("floor.png"),
        PICKUP("pickup.png");

        private String path;

        ImageID(final String path) {
            this.path = path;
        }

        private String getImageName() {
            return path;
        }
    }
}
