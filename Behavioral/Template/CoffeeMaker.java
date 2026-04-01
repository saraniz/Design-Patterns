package Behavioral.Template;

// Purpose: Concrete subclass that customizes coffee-specific steps.
// Syntax: `extends BeverageMaker` reuses the template method from the base class.
public class CoffeeMaker extends BeverageMaker {

    // Purpose: Implements coffee brewing behavior.
    @Override
    void brew() {
        System.out.println("Dripping coffee through filter");
    }

    // Purpose: Implements coffee condiment behavior.
    @Override
    void addCondiments() {
        System.out.println("Adding sugar and milk");
    }
}
