package Creational.Builder;

/* This class is meant to be a parent class for other builders.
It provides common structure, but leaves details to subclasses.
we cannot create objects directly..that means,
PizzaBuilder pb = new PizzaBuilder(); // Error
*/
abstract class PizzaBuilder {
    
    /* This is the object being built step-by-step.
    Every builder that extends this class will use this same pizza object and modify it. 
    Protected ensure this accessible to the child classes and this class also*/
    protected Pizza pizza = new Pizza();
    abstract void buildDough();
    abstract void buildSauce();
    abstract void buildTopping();

    //After building is finished, this method gives the final pizza to the client.
    Pizza getPizza() { return pizza; }
}
