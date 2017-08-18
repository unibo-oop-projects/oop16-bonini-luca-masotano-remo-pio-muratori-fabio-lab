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
                manager.sendAction("stop");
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
    public void handleKey(final KeyEvent e) {
        if (e.getCode().equals(KeyCode.ESCAPE) && e.getEventType().equals(KeyEvent.KEY_RELEASED)) {
            manager.sendAction("start");
            System.out.println(e.getCode() + "asdasd");

            manager.changeState(new GameState(manager));
        }
    }
}