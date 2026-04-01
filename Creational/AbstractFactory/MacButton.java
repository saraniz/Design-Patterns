package Creational.AbstractFactory;

// Concrete product: Mac-style button
public class MacButton implements Button {
    @Override
    public void paint() {
        System.out.println("Mac Button");
    }
}
