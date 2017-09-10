package util;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import javafx.scene.image.Image;

public final class ImageLoader {

    private static ImageLoader singleton;
    private Map<String, Image> loadedImages = new HashMap<>();

    private ImageLoader() { }

    public static ImageLoader get() {
        if (Objects.isNull(singleton)) {
            singleton = new ImageLoader();
        }
        return singleton;
    }
    
    public Image getImage(String imageName) {
        if (!loadedImages.containsKey(imageName)) {
            loadedImages.put(imageName, new Image(this.getClass().getResourceAsStream("/images/" + imageName)));
        }
        return loadedImages.get(imageName);
    }
}
