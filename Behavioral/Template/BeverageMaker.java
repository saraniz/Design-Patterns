package Behavioral.Template;

// Purpose: This abstract class defines the overall beverage-making algorithm.
// Syntax: `abstract class` means this class cannot be instantiated directly.
public abstract class BeverageMaker {

    // Purpose: Template method that defines the fixed order of steps.
    // Syntax: `final` prevents subclasses from changing the algorithm sequence.
    public final void makeBeverage() {
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }

    // Purpose: Step to be customized by each subclass (tea/coffee specific brewing).
    // Syntax: `abstract` method has no body and must be implemented by subclasses.
    abstract void brew();

    // Purpose: Step to be customized by each subclass (different condiments).
    // Syntax: `abstract` forces subclasses to provide behavior.
    abstract void addCondiments();

    // Purpose: Common step reused by all beverages.
    void boilWater() {
        System.out.println("Boiling water");
    }

    // Purpose: Common step reused by all beverages.
    void pourInCup() {
        System.out.println("Pouring into cup");
    }
}
