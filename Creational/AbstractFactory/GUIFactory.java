package Creational.AbstractFactory;

// Abstract factory that creates related UI components
public interface GUIFactory {
    // Creates a platform-specific button
    Button createButton();

    // Creates a platform-specific checkbox
    Checkbox createCheckbox();
}
