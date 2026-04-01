package Behavioral.Observer;

/**
 * this  is oberver interface. any class that wants to be updatd should follow this interface
 * the update method is called when the subject changes its state and needs to notify its observers.
 * the data parameter can be used to pass relevant information about the change, allowing observers to react
 */
public interface Observer {

    void update(String data);
}
