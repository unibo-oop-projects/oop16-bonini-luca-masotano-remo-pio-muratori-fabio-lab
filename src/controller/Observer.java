package controller;

import javafx.event.Event;

/**
 * Handles the user input.
 */
public interface Observer {

    /**
     * @param e
     *            event.
     */
    void onNotify(Event e);

}
