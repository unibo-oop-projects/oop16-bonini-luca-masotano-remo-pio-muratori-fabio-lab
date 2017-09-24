package view;

import java.util.Stack;

import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import util.Pair;
import view.util.ViewStaticUtilities;

/**
 * Implementation of SceneManager.
 */
public class SceneManagerImpl implements SceneManager {

    private Stage stage;
    private StackPane root;
    private Stack<Region> regionStack = new Stack<>();

    /**
     * Constructor the SceneManager class.
     * 
     * @param stage
     *            the javafx Stage object
     */
    public SceneManagerImpl(final Stage stage) {
        this.stage = stage;
        root = new StackPane();
        stage.setResizable(false);
        stage.setTitle("Like A Bullet");
        this.root.setPrefSize(ViewStaticUtilities.getSelectedResolution().getX(),
                ViewStaticUtilities.getSelectedResolution().getY());
        Scene scene = new Scene(root);
        stage.setScene(scene);

        Font.loadFont(this.getClass().getClassLoader().getResourceAsStream("fonts/upheavtt.ttf"), 10);
        stage.getScene().getStylesheets().add("stylesheets/style.css");
        scaleRootContents();
    }

    /**
     * Sets the principal scene graph content, everything else is removed from the
     * scene graph, except the scene root.
     * 
     * @param firstLayer
     *            the layer to set as first and only layer of the stack
     */
    public void setStackHead(final Region firstLayer) {
        this.regionStack.clear();
        this.regionStack.push(firstLayer);
        this.root.getChildren().removeAll(this.root.getChildren());
        this.pushLayer(firstLayer);
        this.scaleRootContents();
    }

    /**
     * Add the specified Region to the scene graph. Since the scene graph root is a
     * StackPane the specified Region will be added as a stack element.
     * 
     * Adding elements automatically scale them so that it will be rendered
     * proportionally to the scene's sizes.
     * 
     * @param layer
     *            the layer to be added to the stack
     */
    public void pushLayer(final Region layer) {
        this.regionStack.push(layer);
        this.root.getChildren().add(layer);
        this.scaleRootContents();
    }

    /**
     * Remove the element at the top of the StackPane collection.
     */
    public void popLayer() {
        this.root.getChildren().remove(this.regionStack.lastElement());
        this.regionStack.pop();
    }

    /**
     * Force the scene graph root ro resize it's contents as well as adapting the
     * window to the new resolution.
     */
    public void scaleRootContents() {
        Pair<Integer, Integer> res = ViewStaticUtilities.getSelectedResolution();
        this.root.setPrefSize(res.getX(), res.getY());

        this.root.getChildren().stream().forEach(e -> {
            e.setScaleX(res.getX() / (double) ViewStaticUtilities.getStandardResolution().getX());
            e.setScaleY(res.getY() / (double) ViewStaticUtilities.getStandardResolution().getY());
        });
        this.stage.sizeToScene();
        this.stage.centerOnScreen();
    }
}
