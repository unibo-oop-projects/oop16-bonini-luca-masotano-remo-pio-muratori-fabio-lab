package view.scene;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import view.MainGUI;
import view.ViewEvent;
import view.ViewEvent.EventType;

/**
 * Contains the behavior of the pause scene.
 *
 */
public class PauseState implements ViewState {

    private MainGUI manager;
    private BorderPane root;

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public PauseState(final MainGUI manager) {
        this.manager = manager;

        VBox hb = new VBox();

        Label title = new Label("Like a BULLET");

        Label pauseText = new Label("Pause");
        pauseText.setId("sottoTitle");
        Button main = new Button("Main menu");
        hb.getChildren().addAll(title, pauseText, main);

        main.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(final ActionEvent e) {
                manager.sendViewEvent(new ViewEvent(EventType.BUTTON_CLICKED, "STOP"));
                manager.changeState(new MenuState(manager));
            }
        });

        hb.setAlignment(Pos.CENTER);

        root = new BorderPane();
        root.setCenter(hb);
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    @Override
    public void handleGameEvent(final String string) {

    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
        if (e.getEventType().equals(KeyEvent.KEY_PRESSED)) {
            manager.sendViewEvent(new ViewEvent(EventType.KEY_PRESSED, e.getCode().toString().toUpperCase()));
        } else if (e.getEventType().equals(KeyEvent.KEY_RELEASED)) {
            String custMessage = e.getCode().toString().toUpperCase();
            if (e.getCode().equals(KeyCode.ESCAPE)) {
                manager.changeState(new GameState(manager));
                custMessage += "_PAUSE";
            }
            manager.sendViewEvent(new ViewEvent(EventType.KEY_RELEASED, custMessage));
        }
    }
}