package controller;

import controller.event.Event;

/**
 * 
 */
public class ClosureObserver implements Observer {

    @Override
    public <E extends Event> void onNotify(final E e) {
        if (e.getMessage().equals("CLOSE_REQUEST")) {
            ControllerImpl.get().exit();
        }

    }

}
