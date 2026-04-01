package Behavioral.State;

// Purpose: Represents the initial state where user can choose a product.
public class ReadyState implements VendingMachineState {

    // Syntax: `@Override` indicates this method implements interface behavior.
    @Override
    public void handleRequest() {
        System.out.println("Ready state: Please select a product.");
    }
}
