package Structural.Adapter.ClassAdapter;

// this is the target interface that the client expects to work with. It defines the method payViaUpi() that takes an amount as an argument. The UpiPayment interface is implemented by the PaymentAdapter class, which is the concrete implementation of the target interface.
public interface UpiPayment {
    void payViaUpi(double amount);
}
