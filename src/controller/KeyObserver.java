package controller;

import javafx.event.Event;
import javafx.scene.input.KeyEvent;
import model.Direction;
import view.ViewEvent;
import view.ViewEvent.EventType;

/**
 * Implements interface InputHandler.
 */
public class KeyObserver implements Observer {

    @Override
    public void onNotify(final ViewEvent e) {
        //da migliorare
        if (e.getMessage().equals("ESCAPE")) {
            if (e.getType().equals(EventType.KEY_RELEASED)) {
                ControllerImpl.get().stopGameLoop();
            } else if (e.getType().equals(EventType.KEY_PRESSED)) {
                ControllerImpl.get().resumeGameLoop();
            }
        }
        if (e.getType().equals(EventType.KEY_PRESSED)) {
            addKey(e.getMessage());

        } else if (e.getType().equals(EventType.KEY_RELEASED)) {
            removeKey(e.getMessage());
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

    /*
     * private Set<Direction> movements = new HashSet<>(); private Set<Direction>
     * shoots = new HashSet<>();
     * 
     * @Override public Set<Direction> getMovements() { return movements; }
     * 
     * @Override public Set<Direction> getShoots() { return shoots; }
     * 
     * @Override public void viewObserver(final Input in) {
     * 
     * switch (in) { default: break; case RESUME:
     * ControllerImpl.get().resumeGameLoop(); break; case STOP: this.cleanKeys();
     * ControllerImpl.get().stopGameLoop(); break; case EXIT:
     * ControllerImpl.get().exit(); break; case NEW_GAME:
     * ControllerImpl.get().newGame(); break; case LOAD_GAME:
     * ControllerImpl.get().loadGame();
     * 
     * }
     * 
     * }
     * 
     * @Override public void addKey(final KeyCode key) {
     * 
     * switch (key) { default: break; case W: movements.add(Direction.UP); break;
     * case A: movements.add(Direction.LEFT); break; case S:
     * movements.add(Direction.DOWN); break; case D: movements.add(Direction.RIGHT);
     * break; case UP: shoots.add(Direction.UP); break; case LEFT:
     * shoots.add(Direction.LEFT); break; case DOWN: shoots.add(Direction.DOWN);
     * break; case RIGHT: shoots.add(Direction.RIGHT); break; }
     * 
     * }
     * 
     * @Override public void removeKey(final KeyCode key) {
     * 
     * switch (key) { default: break; case W: movements.remove(Direction.UP); break;
     * case A: movements.remove(Direction.LEFT); break; case S:
     * movements.remove(Direction.DOWN); break; case D:
     * movements.remove(Direction.RIGHT); break; case UP:
     * shoots.remove(Direction.UP); break; case LEFT: shoots.remove(Direction.LEFT);
     * break; case DOWN: shoots.remove(Direction.DOWN); break; case RIGHT:
     * shoots.remove(Direction.RIGHT); break; }
     * 
     * }
     * 
     * @Override public void cleanKeys() { movements.clear(); shoots.clear();
     * 
     * }
     */
}
