package Structural.Decorator;

/* This is the abstract decorator class. Wraps a component and follows the same interface.
 * The CoffeeDecorator class implements the Coffee interface and has a reference to a 
 * Coffee object. The constructor of the CoffeeDecorator class takes a 
 * Coffee object as an argument and assigns it to the decoratedCoffee variable. 
 * The getDescription() and getCost() methods of the CoffeeDecorator class call the 
 * corresponding methods of the decoratedCoffee object, allowing the decorator to 
 * enhance the functionality of the original coffee object without modifying its structure.
 */
abstract class CoffeeDecorator implements Coffee {

    //store the object being wrapped..protected mean can be accessed to child/sub classes
    protected Coffee decoratedCoffee;

    //constructor that takes a Coffee object and assigns it to the decoratedCoffee variable. 
    //This allows the decorator to wrap the original coffee object and enhance its functionality.
    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    public String getDescription() {
        return decoratedCoffee.getDescription();
    }

    public double getCost() {
        return decoratedCoffee.getCost();
    }
    
}
