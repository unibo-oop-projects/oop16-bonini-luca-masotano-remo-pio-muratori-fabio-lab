package view;

import java.util.ArrayList;
import java.util.List;

import controller.Observer;

/**
 * This class contains a collection of controller.Observer.
 */
public class Observable {

    private List<Observer> observerList = new ArrayList<>();

    /**
     * Adds an Observer to the list of current observers.
     * 
     * @param observer
     *          the specific controller.Observer observer
     */
    public void addObserver(final Observer observer) {
        observerList.add(observer);
    }

    /**
     * Notify each saved observer that an event occurred.
     * 
     * @param event
     *          the specific ViewEvent occurred
     */
    public void notifyAll(final ViewEvent event) {
        observerList.stream().forEach(e -> e.onNotify(event));
    }

    /**
     * Remove every registered observer.
     * 
     * @param obs
     *          the specific observer to be removed
     */
    public void removeObserver(final Observer obs) {
        this.observerList.remove(obs);
    }
}
