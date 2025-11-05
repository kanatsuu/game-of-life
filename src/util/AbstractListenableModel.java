package util;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class for models that can have listeners.
 */
public abstract class AbstractListenableModel {
    /**
     * List of listeners for the model.
     */
    private List<ModelListener> listeners;

    /**
     * Constructor that creates a new list of listeners.
     */
    public AbstractListenableModel() {
        this.listeners = new ArrayList<>();
    }

    /**
     * Adds a listener to the model.
     * @param listener the listener to add
     */
    public void addListener(ModelListener listener) {
        this.listeners.add(listener);
    }

    /**
     * Notifies all listeners that the model has changed.
     */
    protected void fireChange() {
        for (ModelListener listener : listeners) {
            listener.modelUpdated(this);
        }
    }
}
