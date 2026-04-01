package Behavioral.Template;

// Purpose: Client code to demonstrate the Template Method pattern in action.
public class Main {
    public static void main(String[] args) {
        System.out.println("Making tea:");

        // Syntax: parent reference + child object enables polymorphism.
        BeverageMaker teaMaker = new TeaMaker();
        teaMaker.makeBeverage();

        System.out.println("\nMaking coffee:");

        // Same template method, different subclass implementation.
        BeverageMaker coffeeMaker = new CoffeeMaker();
        coffeeMaker.makeBeverage();
    }
}
