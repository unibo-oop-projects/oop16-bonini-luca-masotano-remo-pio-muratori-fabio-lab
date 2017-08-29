package controller;

import javafx.event.ActionEvent;
import javafx.event.Event;

/**
 * 
 */
public class ButtonObserver implements Observer {

    @Override
    public void onNotify(final Event e) {
        if (e.getEventType().equals(ActionEvent.ACTION)) {
            ActionEvent temp = (ActionEvent) e;
        }

    }

}
