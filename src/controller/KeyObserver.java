package controller;

import model.Direction;
import view.ViewEvent;
import view.ViewEvent.EventType;

/**
 * 
 */
public class KeyObserver implements Observer {

    @Override
    public void onNotify(final ViewEvent e) {
        if (e.getMessage().equals("ESCAPE_GAME")) {
            ControllerImpl.get().stopGameLoop();
        } else if (e.getMessage().equals("ESCAPE_PAUSE")) {
            ControllerImpl.get().resumeGameLoop();
        } else { 
            if (e.getType().equals(EventType.KEY_PRESSED)) {
                addKey(e.getMessage());
            } else if (e.getType().equals(EventType.KEY_RELEASED)) {
                removeKey(e.getMessage());
            }
        }
    }

    private void addKey(final String e) {

        switch (e) {
        case "W":
            ControllerImpl.get().addMovements(Direction.UP);
            break;
        case "A":
            ControllerImpl.get().addMovements(Direction.LEFT);
            break;
        case "S":
            ControllerImpl.get().addMovements(Direction.DOWN);
            break;
        case "D":
            ControllerImpl.get().addMovements(Direction.RIGHT);
            break;
        case "UP":
            ControllerImpl.get().addShoots(Direction.UP);
            break;
        case "LEFT":
            ControllerImpl.get().addShoots(Direction.LEFT);
            break;
        case "DOWN":
            ControllerImpl.get().addShoots(Direction.DOWN);
            break;
        case "RIGHT":
            ControllerImpl.get().addShoots(Direction.RIGHT);
            break;
        default:
            break;
        }
    }

    private void removeKey(final String e) {

        switch (e) {
        case "W":
            ControllerImpl.get().removeMovements(Direction.UP);
            break;
        case "A":
            ControllerImpl.get().removeMovements(Direction.LEFT);
            break;
        case "S":
            ControllerImpl.get().removeMovements(Direction.DOWN);
            break;
        case "D":
            ControllerImpl.get().removeMovements(Direction.RIGHT);
            break;
        case "UP":
            ControllerImpl.get().removeShoots(Direction.UP);
            break;
        case "LEFT":
            ControllerImpl.get().removeShoots(Direction.LEFT);
            break;
        case "DOWN":
            ControllerImpl.get().removeShoots(Direction.DOWN);
            break;
        case "RIGHT":
            ControllerImpl.get().removeShoots(Direction.RIGHT);
            break;
        default:
            break;
        }
    }
}
