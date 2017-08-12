package view.scene;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import view.MainGUI;

/**
 * The first scene used by the stage.
 */
public final class InitMenuScene extends Scene {

    private static InitMenuScene ims = new InitMenuScene();

    private InitMenuScene() {
        super(getParent(), MainGUI.getWidth(), MainGUI.getHeight());

        this.getStylesheets().add("style.css");
    }

    private static Parent getParent() {

        VBox hb = new VBox();

        Label title = new Label("Like a BULLET");
        
        Button newGame = new Button("New Game");
        Button continueGame = new Button("Continue");
        continueGame.setDisable(true);
        Button options = new Button("Options");
        options.setDisable(true);
        Button credits = new Button("Credits");
        credits.setDisable(true);

        hb.getChildren().addAll(title, newGame, continueGame,options,credits);

        newGame.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(final ActionEvent e) {
                MainGUI.getInputHandler().viewObserver("start");
                MainGUI.getStage().setScene(InGameScene.getScene());
            }
        });

        hb.setAlignment(Pos.CENTER);

        BorderPane bp = new BorderPane();
        bp.setCenter(hb);
        return bp;
    }

    /**
     * Part of a SINGLETON pattern.
     * @return an initialization of this class.
     */
    public static Scene getScene() {
        return ims;
    }

}
