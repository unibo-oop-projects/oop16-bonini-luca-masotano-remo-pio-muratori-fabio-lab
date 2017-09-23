package view.state;

import java.util.List;
import java.util.Stack;

import controller.Observer;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import view.SceneManager;

public abstract class AbstractGenericState implements ViewState {

    private EventHandler<KeyEvent> genericKeyHandler;

    protected AbstractGenericState() {
        this.genericKeyHandler = event -> {
            if (event.getCode().equals(KeyCode.ESCAPE) && event.getEventType().equals(KeyEvent.KEY_RELEASED)) {
                this.exitState();
            }
            this.specificKeyHandler(event);
        };
    }

    @Override
    public EventHandler<KeyEvent> getKeyEventHandler() {
        return genericKeyHandler;
    }

    protected void specificKeyHandler(KeyEvent event) {
    }

    @Override
    public abstract List<Observer> getObservers();

    @Override
    public abstract void modifyScene(SceneManager manager);

    @Override
    public abstract void modifyStateStack(Stack<ViewState> stateStack);

    protected abstract void exitState();
}
