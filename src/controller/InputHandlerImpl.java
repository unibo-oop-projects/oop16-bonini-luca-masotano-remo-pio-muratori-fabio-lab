package controller;

import java.util.HashSet;
import java.util.Set;

import javafx.scene.input.KeyCode;
import model.Direction;

/**
 * Implements interface InputHandler.
 */
public class InputHandlerImpl implements InputHandler {

    private Set<Direction> movements = new HashSet<>();
    private Set<Direction> shoots = new HashSet<>();

    @Override
    public Set<Direction> getMovements() {
        return movements;
    }

    @Override
    public Set<Direction> getShoots() {
        return shoots;
    }

    @Override
    public void viewObserver(final Input in) {

        switch (in) {
        default:
            break;
        case RESUME:
            ControllerImpl.get().resumeGameLoop();
            break;
        case STOP:
            this.cleanKeys();
            ControllerImpl.get().stopGameLoop();
            break;
        case EXIT:
            ControllerImpl.get().exit();
            break;
        case NEW_GAME:
            ControllerImpl.get().newGame();
            break;
        case LOAD_GAME:
            ControllerImpl.get().loadGame();

        }

    }

    @Override
    public void addKey(final KeyCode key) {

        switch (key) {
        default:
            break;
        case W:
            movements.add(Direction.UP);
            break;
        case A:
            movements.add(Direction.LEFT);
            break;
        case S:
            movements.add(Direction.DOWN);
            break;
        case D:
            movements.add(Direction.RIGHT);
            break;
        case UP:
            shoots.add(Direction.UP);
            break;
        case LEFT:
            shoots.add(Direction.LEFT);
            break;
        case DOWN:
            shoots.add(Direction.DOWN);
            break;
        case RIGHT:
            shoots.add(Direction.RIGHT);
            break;
        }

    }

    @Override
    public void removeKey(final KeyCode key) {

        switch (key) {
        default:
            break;
        case W:
            movements.remove(Direction.UP);
            break;
        case A:
            movements.remove(Direction.LEFT);
            break;
        case S:
            movements.remove(Direction.DOWN);
            break;
        case D:
            movements.remove(Direction.RIGHT);
            break;
        case UP:
            shoots.remove(Direction.UP);
            break;
        case LEFT:
            shoots.remove(Direction.LEFT);
            break;
        case DOWN:
            shoots.remove(Direction.DOWN);
            break;
        case RIGHT:
            shoots.remove(Direction.RIGHT);
            break;
        }

    }

    @Override
    public void cleanKeys() {
        movements.clear();
        shoots.clear();

    }
}
