package Creational.AbstractFactory;

// Concrete product: Windows-style checkbox
public class WindowsCheckbox implements Checkbox {
    @Override
    public void paint() {
        System.out.println("Windows Checkbox");
    }
}
