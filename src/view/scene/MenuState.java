package view.scene;

import controller.Input;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import view.MainGUI;

/**
 * The first scene used by the stage.
 */
public final class MenuState implements ViewState {

    private BorderPane bp;

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public MenuState(final MainGUI manager) {

        VBox hb = new VBox();
        hb.setPrefSize(manager.getWidth(), manager.getHeight());
        Label title = new Label("Like a BULLET");

        Button newGame = new Button("New Game");
        Button continueGame = new Button("Continue");
        continueGame.setDisable(true);
        Button options = new Button("Options");
        options.setDisable(true);
        Button credits = new Button("Credits");
        credits.setDisable(true);

        hb.getChildren().addAll(title, newGame, continueGame, options, credits);

        newGame.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(final ActionEvent e) {
                manager.changeState(new GameState(manager));

                manager.sendAction(Input.NEW_GAME);
            }
        });

        hb.setAlignment(Pos.CENTER);

        this.bp = new BorderPane();
        bp.setCenter(hb);
    }

    @Override
    public Parent getRoot() {
        return bp;
    }

    @Override
    public void handleKeyRelease(final KeyEvent e) {

    }

    @Override
    public void handleKeyPress(final KeyEvent e) {

    }
}
