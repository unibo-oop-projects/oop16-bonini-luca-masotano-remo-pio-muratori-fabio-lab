package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.Observer;
import util.ProxySceneControllerLoader;
import util.ProxySceneControllerLoader.FxmlID;

/**
 * The first scene used by the stage.
 */
public final class MenuState extends PrimaryState {

    private final List<Observer> menuObservers = new ArrayList<>(Arrays.asList(new ButtonObserver()));

    /**
     * Set the parent contents.
     */
    public MenuState() {
        super(ProxySceneControllerLoader.get().getController(FxmlID.MENU));
    }

    @Override
    public List<Observer> getObservers() {
        return menuObservers;
    }

    @Override
    protected void exitState() {
        
    }
}