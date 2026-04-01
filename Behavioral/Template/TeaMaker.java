package Behavioral.Template;

// Purpose: Concrete subclass that customizes tea-specific steps.
// Syntax: `extends BeverageMaker` inherits the template structure.
public class TeaMaker extends BeverageMaker {

    // Purpose: Implements tea brewing behavior.
    // Syntax: `@Override` indicates we are implementing an abstract parent method.
    @Override
    void brew() {
        System.out.println("Steeping the tea");
    }

    // Purpose: Implements tea condiment behavior.
    @Override
    void addCondiments() {
        System.out.println("Adding lemon");
    }
}
