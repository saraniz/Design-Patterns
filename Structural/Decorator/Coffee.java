package Structural.Decorator;

/**
 * This is the component interface that defines the methods that will be implemented by 
 * both the concrete component and the decorators. 
 * The Coffee interface has two methods: 
 * getDescription() and getCost(). The getDescription() method returns a string description 
 * of the coffee, while the getCost() method returns the cost of the coffee as a double.
 */
public interface Coffee {

    String getDescription();
    double getCost();
}
