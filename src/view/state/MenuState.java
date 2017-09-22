package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.Observer;
import util.ResourceLoader;
import util.ResourceLoader.FxmlID;
import view.controller.MenuStateController;

/**
 * The first scene used by the stage.
 */
public final class MenuState extends PrimaryState {

    private List<Observer> menuObservers = new ArrayList<>(Arrays.asList(new ButtonObserver()));

    /**
     * Set the parent contents.
     */
    public MenuState() {
        super(ResourceLoader.get().loadFXML(FxmlID.MENU));
    }

    @Override
    public List<Observer> getObservers() {
        return menuObservers;
    }

    @Override
    protected void exitState() {
        System.out.println("ARE u sure?");
    }
}