package controller.event;

/**
 * 
 */
public class ButtonEventImpl extends StandardEvent implements ButtonEvent {

    private final String state;

    /**
     * @param message
     *            which button is pressed
     * @param state
     *            the view's state
     */
    public ButtonEventImpl(final String message, final String state) {
        super(message);
        this.state = state;
    }

    @Override
    public String getState() {
        return state;
    }
}
