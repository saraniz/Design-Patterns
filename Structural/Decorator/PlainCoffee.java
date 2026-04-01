package Structural.Decorator;

/* This is concrete components. Basic object with original functionality
 * This is the original object that decorators will enhance.
 */
public class PlainCoffee implements Coffee {

    public String getDescription() {
        return "Plain Coffee";
    }
    public double getCost() {
        return 2.0;
    }
    
}
