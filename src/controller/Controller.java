package controller;

/**
 * Starts GameController and returns it.
 */
public class Controller {

    private static Controller c = new Controller();

    private final GameController gamecontrollerimpl = new GameControllerImpl();

    /*@return gameloop*/

    public GameController getGameLoop() {
        return gamecontrollerimpl;
    }

    /*@return controller*/

    public static Controller get() {
        return c;
    }

}