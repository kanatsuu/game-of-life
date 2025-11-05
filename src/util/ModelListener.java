package util;

/**
 * Interface for classes that listen for changes in a model.
 */
public interface ModelListener {
    /**
     * Called when the model has been updated.
     * @param source The object that updated the model.
     */
    public void modelUpdated(Object source);
}
