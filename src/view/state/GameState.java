package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.KeyObserver;
import controller.Observer;
import controller.event.KeyEvent.KeyEventType;
import controller.event.KeyEventImpl;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import util.ProxySceneControllerLoader;
import util.ProxySceneControllerLoader.FxmlID;
import view.MainGUI;
import view.controller.ControllerFXML;
import view.controller.GameSceneControllerImpl;

/**
 * The view state representing the game.
 */
public final class GameState extends PrimaryState {

    private static GameSceneControllerImpl controller;
    private List<Observer> gameObservers = new ArrayList<>(Arrays.asList(new KeyObserver()));

    /**
     * Constructor used to properly set the {@link ControllerFXML} variable used in {@link PrimaryState}.
     */
    public GameState() {
        super(setController());
    }

    @Override
    public List<Observer> getObservers() {
        return this.gameObservers;
    }

    @Override
    public void exitState() {
        MainGUI.get().pushState(new PauseState());
    }

    @Override
    protected void specificKeyHandler(final KeyEvent event) {
        if (event.getEventType().equals(KeyEvent.KEY_PRESSED)) {
            MainGUI.get().sendViewEvent(new KeyEventImpl(event.getCode().toString(), KeyEventType.KEY_PRESSED, "GAME"));
        } else if (event.getEventType().equals(KeyEvent.KEY_RELEASED)) {
            MainGUI.get()
                    .sendViewEvent(new KeyEventImpl(event.getCode().toString(), KeyEventType.KEY_RELEASED, "GAME"));
        }

        if (event.getCode().equals(KeyCode.TAB) && event.getEventType().equals(KeyEvent.KEY_PRESSED)) {
            controller.resizeMap(true);
        }

        if (event.getCode().equals(KeyCode.TAB) && event.getEventType().equals(KeyEvent.KEY_RELEASED)) {
            controller.resizeMap(false);
        }
    }

    private static ControllerFXML setController() {
        controller = (GameSceneControllerImpl) ProxySceneControllerLoader.get().getController(FxmlID.GAME);
        return controller;
    }
}