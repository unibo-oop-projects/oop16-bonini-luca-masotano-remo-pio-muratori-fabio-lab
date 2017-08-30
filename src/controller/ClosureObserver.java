package controller;

import view.ViewEvent;
import view.ViewEvent.EventType;

/**
 * 
 */
public class ClosureObserver implements Observer {

    @Override
    public void onNotify(final ViewEvent e) {
        if (e.getType().equals(EventType.CLOSE_REQUEST)) {
            ControllerImpl.get().exit();
        }

    }

}
