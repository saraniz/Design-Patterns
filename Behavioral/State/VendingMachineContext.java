package Behavioral.State;

// Purpose: Context class holds a reference to the current state object.
// It delegates request handling to the active state.
public class VendingMachineContext {
    private VendingMachineState state;

    // Purpose: Changes machine behavior at runtime by swapping state objects.
    public void setState(VendingMachineState state) {
        this.state = state;
    }

    // Purpose: Delegates request processing to current state.
    // Syntax: Null check prevents runtime error if state is not set yet.
    public void request() {
        if (state == null) {
            System.out.println("State not set.");
            return;
        }
        state.handleRequest();
    }
}
