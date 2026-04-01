package Creational.AbstractFactory;

// Concrete product: Windows-style button
public class WindowsButton implements Button {
    @Override
    public void paint() {
        System.out.println("Windows Button");
    }
}
