package controller;

import java.util.Set;

import javafx.scene.input.KeyCode;

import java.util.HashSet;

/**
 * Implements interface InputHandler.
 */
public class InputHandlerImpl implements InputHandler {

    private Set<Input> inputs = new HashSet<>();

    @Override
    public void viewObserver(final KeyCode k) {

        switch (k) {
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

    @Override
    public void viewObserver(final String string) {

        switch (string) {
        default:
            break;
        case "start":
            Controller.get().startGameLoop();
            Controller.get().setLoop(true);
            break;
        case "stop":
            Controller.get().setLoop(false);
            break;
        case "exit":
            Controller.get().stopGameLoop();
            break;

        }

    }

}
