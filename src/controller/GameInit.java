package controller;

/**
 * Main class where the game is launched.
 */
public final class GameInit {

    private GameInit() {

    }

    /**
     * Launches the game.
     * 
     * @param args
     *            not used
     */
    public static void main(final String[] args) {

        ControllerImpl.get().initView();
    }

}
