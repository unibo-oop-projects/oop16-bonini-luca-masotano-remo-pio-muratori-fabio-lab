package controller;

import java.util.Set;
import java.util.TreeSet;

import javafx.scene.input.KeyCode;
import model.Player;

import java.util.HashSet;
import java.util.Optional;

/**
 * Implements interface InputHandler.
 */
public class InputHandlerImpl implements InputHandler {

    private static Set<Player.Direction> movements = new HashSet<>();
    private static Optional<Player.Direction> shoots = Optional.empty();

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

        return shoots;
    }

    @Override
    public void viewObserver(final String string) {

        switch (string) {
        default:
            break;
        case "start":
            ControllerImpl.get().getGameLoop().start();
            break;
        case "stop":
            ControllerImpl.get().getGameLoop().stop();
            break;
        case "exit":
            ControllerImpl.get().getGameLoop().stop();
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
            shoots = Optional.of(Player.Direction.UP);
            break;
        case LEFT:
            shoots = Optional.of(Player.Direction.LEFT);
            break;
        case DOWN:
            shoots = Optional.of(Player.Direction.DOWN);
            break;
        case RIGHT:
            shoots = Optional.of(Player.Direction.RIGHT);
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
            shoots = Optional.empty();
            break;
        case LEFT:
            shoots = Optional.empty();
            break;
        case DOWN:
            shoots = Optional.empty();
            break;
        case RIGHT:
            shoots = Optional.empty();
            break;
        }

    }
}
