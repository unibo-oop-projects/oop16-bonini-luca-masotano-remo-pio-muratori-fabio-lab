package controller;

import java.util.Set;
import java.util.TreeSet;

import com.sun.media.jfxmedia.events.PlayerStateEvent.PlayerState;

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

    @Override
    public void viewObserver(final Set<KeyCode> k) {
        for (KeyCode elem : k) {
            switch (elem) {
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
    }

    /**
     * @return a collection of stored movement inputs
     */
    public static Set<Player.Direction> getMovements() {
        Set<Player.Direction> n = new TreeSet<>(movements);
        movements.clear();
        return n;
    }

    /**
     * @return a collection of stored shoot inputs
     */
    public static Optional<Player.Direction> getShoots() {
        Optional<Player.Direction> n = shoots;
        shoots = Optional.empty();
        return n;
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
}
