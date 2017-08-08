package view;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

/**
 * Implementation of GameView Interface;
 * provides some useful methods to handle objects and render them.
 */
public class GameViewImpl implements GameView {

    private Set<Object> staticObjects;
    private Set<Object> dynamicObjects;

    @Override
    public void setDynamicCollection(Set collection) {
        this.dynamicObjects = collection;
    }

    @Override
    public void setStaticCollection(Set collection) {
        this.staticObjects = collection;
        
    }

    @Override
    public void renderObjects() {
        // TODO Auto-generated method stub
    }

}
