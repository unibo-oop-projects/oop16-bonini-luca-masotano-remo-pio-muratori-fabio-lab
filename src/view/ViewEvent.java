package view;

/**
 * This class represents an event generated in the view.
 */
public class ViewEvent {

    private final EventType type;
    private final String message;

    /**
     * Iniitalize a ViewEvent object.
     * 
     * @param type
     *          the type of event occurred
     * @param message
     *          the message carried by the event
     */
    public ViewEvent(final EventType type, final String message) {
        this.type = type;
        this.message = message;
    }

    /**
     * Getter of the type of this particular event.
     * @return
     *          the specific EventType
     */
    public EventType getType() {
        return type;
    }

    /**
     * Getter of the message of this particular event.
     * @return
     *          the specific String containing the message
     */
    public String getMessage() {
        return message;
    }

    private enum EventType {
        KEY_EVENT, BUTTON_EVENT;
    }
}
