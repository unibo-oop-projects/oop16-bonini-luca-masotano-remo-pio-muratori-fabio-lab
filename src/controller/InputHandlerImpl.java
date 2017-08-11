package controller;

import java.util.Set;
import java.util.TreeSet;

import javafx.scene.input.KeyCode;

import java.util.HashSet;

/**
 * Implements interface InputHandler.
 */
public class InputHandlerImpl implements InputHandler {

    private static Set<Input> inputs = new HashSet<>();

    @Override
    public void viewObserver(final Set<KeyCode> k) {
        for (KeyCode elem : k) {
            switch (elem) {
            default:
                break;
            case W:
                inputs.add(Input.MOVE_UP);
                break;
            case A:
                inputs.add(Input.MOVE_LEFT);
                break;
            case S:
                inputs.add(Input.MOVE_DOWN);
                break;
            case D:
                inputs.add(Input.MOVE_RIGHT);
                break;
            case UP:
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
                break;
            }
        }
    }

    /**
     * @return a collection of stored inputs
     */
    public static Set<Input> getInputs() {
        Set<Input> n = new TreeSet<>(inputs);
        inputs.clear();
        return n;
    }

    @Override
    public void viewObserver(final String string) {

        switch (string) {
        default:
            break;
        case "start":
            Controller.get().getGameLoop().start();
            break;
        case "stop":
            Controller.get().getGameLoop().stop();
            break;
        case "exit":
            Controller.get().getGameLoop().stop();
            break;

        }

    }
}
