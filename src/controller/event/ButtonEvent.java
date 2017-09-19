package controller.event;

/**
 * Button pressed event.
 */
public interface ButtonEvent extends Event {

    /**
     * @return view state when the event is generated
     */
    String getState();
}
