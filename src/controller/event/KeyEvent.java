package controller.event;

/**
 * Key pressed event.
 */
public interface KeyEvent extends Event {

    /**
     * @return if the key is pressed or released
     */
    KeyEventType getType();

    /**
     * @return view state when the event is generated
     */
    String getState();

    /**
     * The two different Types of event.
     */
    enum KeyEventType {
        KEY_PRESSED, KEY_RELEASED;
    }
}
