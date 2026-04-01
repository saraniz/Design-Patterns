package Behavioral.State;

// Purpose: Represents payment-completed/pending-dispense stage.
public class PaymentPendingState implements VendingMachineState {

    @Override
    public void handleRequest() {
        System.out.println("Payment pending state: Dispensing product.");
    }
}
