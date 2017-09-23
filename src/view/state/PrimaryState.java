package view.state;

import java.util.List;
import java.util.Stack;

import controller.Observer;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import view.SceneManager;
import view.controller.ControllerFXML;

public abstract class PrimaryState implements ViewState {

    private EventHandler<KeyEvent> commonPrincipalKeyHandler;
    private ControllerFXML controller;

    public PrimaryState(ControllerFXML controller) {
        this.controller = controller;
        this.controller.openAnimation();
        this.commonPrincipalKeyHandler = event -> {
            if (event.getCode().equals(KeyCode.ESCAPE) && event.getEventType().equals(KeyEvent.KEY_RELEASED)) {
                this.exitState();
            }

            this.specificKeyHandler(event);
        };
    }

    @Override
    public EventHandler<KeyEvent> handleKeyEvent() {
        return commonPrincipalKeyHandler;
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

    protected void specificKeyHandler(final KeyEvent event) {

    }

    @Override
    public abstract List<Observer> getObservers();

    protected abstract void exitState();
}
