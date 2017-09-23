package util;

import javafx.scene.image.Image;
import util.ProxyImageLoader.ImageID;

public interface ImageLoader {

    /**
     * Getter of an Image object.
     * 
     * @param identifier
     *          the Image identifier used in the ImageID enum to identify a specific image
     * @return
     *          the Image object relative to it's identifier contained in the ImageID enum
     */
    Image getImage(ImageID identifier);
}
