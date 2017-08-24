package view.scene;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import view.MainGUI;

/**
 * The first scene used by the stage.
 */
public final class MenuState implements ViewState {

    private BorderPane root;

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public MenuState(final MainGUI manager) {

        final FXMLLoader loader = new FXMLLoader();
        final String fxmlDocPath = "res/view/mainMenu/mainMenuFXML.fxml";
        FileInputStream fxmlStream = null;
        try {
            fxmlStream = new FileInputStream(fxmlDocPath);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        try {
            this.root = (BorderPane) loader.load(fxmlStream);
        } catch (IOException e) {
            e.printStackTrace();
        }

        final MenuStateController controller = 
                loader.<MenuStateController>getController();
        controller.initData(manager);



        /* VBox hb = new VBox();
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

        this.root = new BorderPane();
        root.setCenter(hb);*/
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    @Override
    public void handleKeyRelease(final KeyEvent e) {

    }

    @Override
    public void handleKeyPress(final KeyEvent e) {

    }
}
