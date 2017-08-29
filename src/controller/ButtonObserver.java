package controller;

import javafx.event.ActionEvent;
import javafx.event.Event;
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
