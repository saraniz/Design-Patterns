package Creational.Builder;

public class Main {
     public static void main(String[] args) {

        // Create a Margherita pizza using the builder pattern. 
        // Choose what type of pizza to build.
        PizzaBuilder builder = new MargheritaBuilder();

        //create a chef and pass the builder to it. The chef will use the builder to construct the pizza step by step.
        Chef chef = new Chef(builder);
        
        // Finally, get the constructed pizza from the chef and print its details. The toString method of the Pizza class will display the pizza's attributes.
        // method to return the final pizza object after all the building steps are completed. This allows the client code to obtain the fully constructed pizza and use it as needed.
        Pizza pizza = chef.constructPizza();
        System.out.println("Pizza ready: " + pizza);
    }
}
