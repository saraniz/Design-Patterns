package Creational.AbstractFactory;

// Client code: uses factories to create families of related products
public class Main {
    private static GUIFactory factory;

    public static void main(String[] args) {
        // Use Windows factory
        factory = new WindowsFactory();
        Button btn = factory.createButton();
        btn.paint();
        Checkbox cb = factory.createCheckbox();
        cb.paint();

        // Switch to Mac factory
        factory = new MacFactory();
        btn = factory.createButton();
        btn.paint();
        cb = factory.createCheckbox();
        cb.paint();
    }
}
