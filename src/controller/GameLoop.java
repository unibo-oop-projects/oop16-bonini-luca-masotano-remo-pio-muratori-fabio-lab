package controller;

/**
 * Requests the model updates and passes the objects to the view in order to be
 * rendered.
 */
public interface GameLoop {

    /**
     * Starts the game loop.
     */
    void start();

    /**
     * Stops the game loop.
     */
    void stop();

    /**
     * @return if the gameloop is running returns true otherwise false
     */
    boolean isRunning();

}
