package view.state;

import java.util.Collections;
import java.util.List;
import java.util.Stack;

import controller.Observer;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import util.ProxySceneControllerLoader;
import util.ProxySceneControllerLoader.FxmlID;
import view.MainGUI;
import view.SceneManager;
import view.controller.ControllerFXML;

public class WindowState implements ViewState {

    private EventHandler<KeyEvent> commonWindowKeyHandler;
    private ControllerFXML controller;

    public WindowState(FxmlID controllerIdentifier) {
        this.controller = ProxySceneControllerLoader.get().getController(controllerIdentifier);
        this.controller.openAnimation();
        this.commonWindowKeyHandler = event -> {
            if (event.getCode().equals(KeyCode.ESCAPE) && event.getEventType().equals(KeyEvent.KEY_RELEASED)) {
                this.controller.closeAnimation(() -> MainGUI.get().popState());
            }

            this.specificWindowKeyHandler(event);
        };
    }

    @Override
    public EventHandler<KeyEvent> handleKeyEvent() {
        return commonWindowKeyHandler;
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

    protected void specificWindowKeyHandler(KeyEvent event) {

    }
}
