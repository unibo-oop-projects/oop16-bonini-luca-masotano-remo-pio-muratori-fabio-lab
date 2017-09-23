package view.state;

import java.util.Collections;
import java.util.List;
import java.util.Stack;

import controller.Observer;
import util.ProxySceneControllerLoader;
import util.ProxySceneControllerLoader.FxmlID;
import view.MainGUI;
import view.SceneManager;
import view.controller.ControllerFXML;

public class WindowState extends AbstractGenericState {

    private ControllerFXML controller;

    public WindowState(FxmlID controllerIdentifier) {
        this.controller = ProxySceneControllerLoader.get().getController(controllerIdentifier);
        this.controller.openAnimation();
    }

    @Override
    public void modifyScene(final SceneManager manager) {
        manager.pushLayer(this.controller.getRoot());
    }

    @Override
    public void modifyStateStack(final Stack<ViewState> stateStack) {
        stateStack.push(this);
    }

    @Override
    public List<Observer> getObservers() {
        return Collections.emptyList();
    }

    @Override
    protected void exitState() {
        this.controller.closeAnimation(() -> MainGUI.get().popState());
    }
}
