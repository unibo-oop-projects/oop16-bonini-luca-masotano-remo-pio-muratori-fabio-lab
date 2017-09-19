package controller;

import controller.event.Event;

/**
 * Handles the user input.
 */
public interface Observer {

    /**
     * @param e
     *            event
     * @param <E>
     *            event type
     */
    <E extends Event> void onNotify(E e);

}
