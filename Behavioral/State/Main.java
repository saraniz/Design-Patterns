package Behavioral.State;

// Purpose: Client code demonstrating the State pattern flow.
public class Main {
    public static void main(String[] args) {
        VendingMachineContext vendingMachine = new VendingMachineContext();

        // Ready state behavior.
        vendingMachine.setState(new ReadyState());
        vendingMachine.request();

        // Product selected behavior.
        vendingMachine.setState(new ProductSelectedState());
        vendingMachine.request();

        // Payment pending / dispensing behavior.
        vendingMachine.setState(new PaymentPendingState());
        vendingMachine.request();

        // Out-of-stock behavior.
        vendingMachine.setState(new OutOfStockState());
        vendingMachine.request();
    }
}
