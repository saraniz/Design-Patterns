package Structural.Adapter.ClassAdapter;

// // This is the client code that uses the target interface to make a payment. 
// //The Store class creates an instance of the PaymentAdapter class, 
// //which is the adapter that allows the client to use the CreditCardMachine class 
// through the UpiPayment interface. The client calls the payViaUpi() method on the adapter, 
// which internally calls the swipeCard() method of the CreditCardMachine class to process the 
// payment. This way, the client can use the new UPI payment method without changing its existing 
// code that relies on the CreditCardMachine class.
public class Store {
    public static void main(String[] args) {
        UpiPayment payment = new PaymentAdapter();
        payment.payViaUpi(2500);
    }
}
