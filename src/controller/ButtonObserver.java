package controller;

import view.ViewEvent;
import view.ViewEvent.EventType;

/**
 * 
 */
public class ButtonObserver implements Observer {

    @Override
    public void onNotify(final ViewEvent e) {
        if (e.getType().equals(EventType.BUTTON_CLICKED)) {
            switch (e.getMessage()) { 
            default: break; 
            case "RESUME":
                ControllerImpl.get().resumeGameLoop(); 
                break; 
            case "STOP": 
                ControllerImpl.get().stopGameLoop(); 
                break; 
            case "EXIT":
                ControllerImpl.get().exit(); 
                Runtime.getRuntime().exit(0);
                break; 
            case "NEW_GAME":
                ControllerImpl.get().newGame(); 
                break; 
            case "LOAD_GAME":
                ControllerImpl.get().loadGame();

            }
        }

    }

}
