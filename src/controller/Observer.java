package controller;

import javafx.event.Event;
import view.ViewEvent;

/**
 * Handles the user input.
 */
public interface Observer {

    /**
     * @param e
     *            event.
     */
    void onNotify(ViewEvent e);

}
