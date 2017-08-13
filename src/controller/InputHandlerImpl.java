package controller;

import java.util.Set;
import java.util.TreeSet;

import javafx.scene.input.KeyCode;
import model.Player;

import java.util.HashSet;

/**
 * Implements interface InputHandler.
 */
public class InputHandlerImpl implements InputHandler {

    private static Set<Player.Direction> inputs = new HashSet<>();

    @Override
    public void viewObserver(final Set<KeyCode> k) {
        for (KeyCode elem : k) {
            switch (elem) {
            default:
                break;
            case W:
                inputs.add(Player.Direction.UP);
                break;
            case A:
                inputs.add(Player.Direction.LEFT);
                break;
            case S:
                inputs.add(Player.Direction.DOWN);
                break;
            case D:
                inputs.add(Player.Direction.RIGHT);
                break;
            /*case UP:
                inputs.add(Input.SHOOT_UP);
                break;
            case LEFT:
                inputs.add(Input.SHOOT_LEFT);
                break;
            case DOWN:
                inputs.add(Input.SHOOT_DOWN);
                break;
            case RIGHT:
                inputs.add(Input.SHOOT_RIGHT);
                break;*/
            }
        }
    }

    /**
     * @return a collection of stored inputs
     */
    public static Set<Player.Direction> getInputs() {
        Set<Player.Direction> n = new TreeSet<>(inputs);
        inputs.clear();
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
