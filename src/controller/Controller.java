package controller;

/**
 * Starts GameController and returns it.
 */
public class Controller {

    private static Controller c = new Controller();

    private final GameController gamecontrollerimpl = new GameControllerImpl();

    /**
     * @return the gameloop
     */
    public GameController getGameLoop() {
        return gamecontrollerimpl;
    }

    /**
     * @return the controller
     */
    public static Controller get() {
        return c;
    }

}