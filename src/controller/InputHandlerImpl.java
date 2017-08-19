package controller;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import javafx.scene.input.KeyCode;
import model.Player;

/**
 * Implements interface InputHandler.
 */
public class InputHandlerImpl implements InputHandler {

    private static Set<Player.Direction> movements = new HashSet<>();
    private static Set<Player.Direction> shoots = new HashSet<>();

    /**
     * @return a collection of stored movement inputs
     */
    public static Set<Player.Direction> getMovements() {

        return movements;
    }

    /**
     * @return a collection of stored shoot inputs
     */
    public static Optional<Player.Direction> getShoots() {
        if (!shoots.isEmpty()) {
            return Optional.of(shoots.iterator().next());
        }
        return Optional.empty();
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

        }

    }

    @Override
    public void addKey(final KeyCode key) {

        switch (key) {
        default:
            break;
        case W:
            movements.add(Player.Direction.UP);
            break;
        case A:
            movements.add(Player.Direction.LEFT);
            break;
        case S:
            movements.add(Player.Direction.DOWN);
            break;
        case D:
            movements.add(Player.Direction.RIGHT);
            break;
        case UP:
            shoots.add(Player.Direction.UP);
            break;
        case LEFT:
            shoots.add(Player.Direction.LEFT);
            break;
        case DOWN:
            shoots.add(Player.Direction.DOWN);
            break;
        case RIGHT:
            shoots.add(Player.Direction.RIGHT);
            break;
        }

    }

    @Override
    public void removeKey(final KeyCode key) {

        switch (key) {
        default:
            break;
        case W:
            movements.remove(Player.Direction.UP);
            break;
        case A:
            movements.remove(Player.Direction.LEFT);
            break;
        case S:
            movements.remove(Player.Direction.DOWN);
            break;
        case D:
            movements.remove(Player.Direction.RIGHT);
            break;
        case UP:
            shoots.remove(Player.Direction.UP);
            break;
        case LEFT:
            shoots.remove(Player.Direction.LEFT);
            break;
        case DOWN:
            shoots.remove(Player.Direction.DOWN);
            break;
        case RIGHT:
            shoots.remove(Player.Direction.RIGHT);
            break;
        }

    }

    @Override
    public void cleanKeys() {
        movements.clear();
        shoots.clear();

    }
}
