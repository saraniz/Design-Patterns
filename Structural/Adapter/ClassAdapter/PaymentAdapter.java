package Structural.Adapter.ClassAdapter;

/* This line does two important things.

    A) extends CreditCardMachine

    Inheritance:
    PaymentAdapter becomes a child of CreditCardMachine.

    It automatically gets all non-private methods of the parent.

    So it can directly use:

    swipeCard()

    without creating an object.

    B) implements UpiPayment

    This forces the adapter to provide the method:

    payViaUpi()

    So the adapter must follow the new system’s rules. */

public class PaymentAdapter extends CreditCardMachine implements UpiPayment {

    @Override
    public void payViaUpi(double amount) {
        swipeCard(amount);
    }
}
