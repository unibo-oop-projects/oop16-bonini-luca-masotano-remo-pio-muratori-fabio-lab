package controller.event;

/**
 * 
 */
public class StandardEvent implements Event {

    private final String message;

    /**
     * @param m
     *            event's message
     */
    public StandardEvent(final String m) {
        this.message = m;
    }

    /**
     * @return the event's message
     */
    public String getMessage() {
        return message;
    }
}
