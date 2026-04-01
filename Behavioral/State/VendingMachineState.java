package Behavioral.State;

// Purpose: State interface defines the behavior contract for all machine states.
// Syntax: Any class that `implements VendingMachineState` must define `handleRequest()`.
public interface VendingMachineState {

    // Purpose: Executes state-specific behavior when a request is made.
    void handleRequest();
}
