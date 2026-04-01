package Structural.Adapter.ClassAdapter;

// this is the adaptee class. that mean this is the old existinng incompatible class
public class CreditCardMachine {
    public void swipeCard(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}
