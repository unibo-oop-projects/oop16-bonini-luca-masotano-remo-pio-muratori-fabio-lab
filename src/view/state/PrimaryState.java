package view.state;

import java.util.List;
import java.util.Stack;

import controller.Observer;
import view.SceneManager;
import view.controller.ControllerFXML;

/**
 * This abstract class represents an "important" state. Those kind of states
 * modify the scene by setting themself as the only content of the scene graph
 * and similarly setting themself as the only state of the state stack.
 */
public abstract class PrimaryState extends AbstractGenericState {

    private ControllerFXML controller;

    /**
     * Contructor of PrimaryState class.
     * 
     * @param controller
     *          the initialized controller passed by subclasses.
     */
    public PrimaryState(final ControllerFXML controller) {
        this.controller = controller;
        this.controller.openAnimation();
    }

    @Override
    public void modifyScene(final SceneManager manager) {
        manager.setStackHead(this.controller.getRoot());
    }

    @Override
    public void modifyStateStack(final Stack<ViewState> stateStack) {
        stateStack.clear();
        stateStack.push(this);
    }

    @Override
    public abstract List<Observer> getObservers();
}
