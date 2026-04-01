package Behavioral.State;

// Purpose: Represents state after product selection.
public class ProductSelectedState implements VendingMachineState {

    @Override
    public void handleRequest() {
        System.out.println("Product selected state: Processing payment.");
    }
}
