package util;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import javafx.scene.image.Image;

public final class ImageLoader {

    private static ImageLoader singleton;
    private Map<ImageID, Image> loadedImages = new HashMap<>();

    private ImageLoader() { }

    public static ImageLoader get() {
        if (Objects.isNull(singleton)) {
            singleton = new ImageLoader();
        }
        return singleton;
    }

    public Image getImage(ImageID identifier) {
        if (!loadedImages.containsKey(identifier)) {
            loadedImages.put(identifier, new Image(this.getClass().getResourceAsStream("/images/" + identifier.getImageName())));
        }
        return loadedImages.get(identifier);
    }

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
        FULL_HEART("fullheart.png"),
        HALF_HEART("halfheart.png"),
        EMPTY_HEARTH("emptyheart.png"),
        MAP_BACKGROUND("mapborder.png"),
        UNCHECKED_ROOM("room.png"),
        CHECKED_ROOM("visitedroom.png"),
        CURRENT_ROOM("selectedroom.png"),
        FLOOR("floor.png");
        
        private String path;

        private ImageID(String path) {
            this.path = path;
        }

        public String getImageName() {
            return path;
        }
    }
}
