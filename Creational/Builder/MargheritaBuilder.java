package Creational.Builder;

//concrete classes that implements the steps defined in the abstract builder to create a specific type of pizza
//actual classes that will be used to create specific pizza objects by implementing the buildDough, buildSauce, and buildTopping methods defined in the PizzaBuilder abstract class
public class MargheritaBuilder extends PizzaBuilder {
    void buildDough() { pizza.setDough("Thin Crust"); }
    void buildSauce() { pizza.setSauce("Tomato"); }
    void buildTopping() { pizza.setTopping("Cheese"); }
}
