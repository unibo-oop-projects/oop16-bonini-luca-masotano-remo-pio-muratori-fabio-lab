package view.scene;

import javafx.scene.Parent;
import javafx.scene.input.KeyEvent;

public interface ViewState {

    Parent getRoot();

    void handleKey(KeyEvent e);
}
