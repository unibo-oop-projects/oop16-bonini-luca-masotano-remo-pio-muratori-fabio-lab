package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.KeyObserver;
import controller.Observer;
import controller.event.KeyEvent.KeyEventType;
import controller.event.KeyEventImpl;
import javafx.scene.input.KeyEvent;
import util.ProxySceneControllerLoader.FxmlID;
import view.MainGUI;

/**
 * Contains the behavior of the pause scene.
 */
public class PauseState extends WindowState {

    private List<Observer> pauseObservers = new ArrayList<>(Arrays.asList(new KeyObserver(), new ButtonObserver()));

    /**
     * Set the parent contents.
     */
    public PauseState() {
        super(FxmlID.PAUSE);
    }

    protected void specificWindowKeyHandler(final KeyEvent event) {
        if (event.getEventType().equals(KeyEvent.KEY_PRESSED)) {
            MainGUI.get()
                    .sendViewEvent(new KeyEventImpl(event.getCode().toString(), KeyEventType.KEY_PRESSED, "PAUSE"));
        } else if (event.getEventType().equals(KeyEvent.KEY_RELEASED)) {
            MainGUI.get()
                    .sendViewEvent(new KeyEventImpl(event.getCode().toString(), KeyEventType.KEY_RELEASED, "PAUSE"));
        }
    }

    @Override
    public List<Observer> getObservers() {
        return this.pauseObservers;
    }
}