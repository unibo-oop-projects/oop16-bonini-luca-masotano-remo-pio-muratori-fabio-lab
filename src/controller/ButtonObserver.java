package controller;

import controller.event.Event;
import controller.event.ButtonEvent;

/**
 * 
 */
public class ButtonObserver implements Observer {

    @Override
    public <E extends Event> void onNotify(final E e) {
        if (e instanceof ButtonEvent) {
            final ButtonEvent event = (ButtonEvent) e;
            switch (event.getMessage()) {
            case "Continue":
                ControllerImpl.get().resumeGameLoop();
                break;
            case "Exit":
                ControllerImpl.get().exit();
                Runtime.getRuntime().exit(0);
                break;
            case "New":
                ControllerImpl.get().newGame();
                break;
            case "Load":
                ControllerImpl.get().loadGame();
            default:
                break;

            }
        }

    }

}
