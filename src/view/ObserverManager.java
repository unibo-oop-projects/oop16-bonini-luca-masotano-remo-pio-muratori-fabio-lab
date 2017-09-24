package view;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import controller.Observer;
import controller.event.Event;

/**
 * Class used both to comunicate with a collection of
 * {@link controller.Observer} and manage it. Each state should provide it's own
 * observers and notify them when an event is generated.
 */
public class ObserverManager {

    private List<Observer> observerList = new ArrayList<>();

    /**
     * Notify each saved observer that an event occurred.
     * 
     * @param event
     *            the specific ViewEvent occurred
     */
    public void notifyAll(final Event event) {
        observerList.stream().forEach(e -> {
            e.onNotify(event);
        });
    }

    /**
     * Adds an Observer to the list of current observers.
     * 
     * @param observer
     *            the specific controller.Observer observer
     */
    public void addObserver(final Observer observer) {
        observerList.add(observer);
    }

    /**
     * Remove the specified observer from the collection of observers.
     * 
     * @param obs
     *            the specific observer to be removed
     */
    public void removeObserver(final Observer obs) {
        if (!this.observerList.contains(obs)) {
            throw new NoSuchElementException();
        }
        this.observerList.remove(obs);
    }
}
