package controller.event;

/**
 * Button pressed event.
 */
public interface ButtonEvent extends Event {

    /**
     * @return the view's state when the event is generated
     */
    String getState();
}
