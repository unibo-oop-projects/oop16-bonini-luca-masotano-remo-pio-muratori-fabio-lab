package controller;

/**
 * Starts GameController and returns it.
 */
public class Controller {

    private static Controller c = new Controller();

    private final GameController gamecontrollerimpl = new GameControllerImpl();

    /**
     * @return gameloop
     */
    public GameController getGameLoop() {
        return gamecontrollerimpl;
    }

    /**
     * Starts game loop.
     */
    public void startGameLoop() {
        gamecontrollerimpl.start();
    }

    /**
     * Stops game loop.
     */
    public void stopGameLoop() {
        gamecontrollerimpl.stop();
    }

    /**
     * @param va sets game loop
     */
    public void setLoop(final boolean va) {
        gamecontrollerimpl.setRunning(va);
    }

    /**
     * @return controller
     */
    public static Controller get() {
        return c;
    }

}