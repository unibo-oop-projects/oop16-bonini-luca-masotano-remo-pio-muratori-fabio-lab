package view.state;

import java.util.List;
import java.util.Stack;

import controller.Observer;
import view.SceneManager;
import view.controller.ControllerFXML;

public abstract class PrimaryState extends AbstractGenericState {

    private ControllerFXML controller;

    public PrimaryState(ControllerFXML controller) {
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
