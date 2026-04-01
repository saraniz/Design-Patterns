package Structural.Decorator;

/* This is the concrete decortors. Add new features or modify behavior. */
public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee); // call the constructor of the CoffeeDecorator class to initialize the decoratedCoffee variable with the original coffee object. This allows the MilkDecorator to wrap the original coffee object and enhance its functionality by adding milk to it.
    }

    public String getDescription() {
        return decoratedCoffee.getDescription() + ", Milk";
    }

    public double getCost() {
        return decoratedCoffee.getCost() + 0.5;
    }
}
