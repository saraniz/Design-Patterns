package Creational.Builder;

//director class of builder pattern. it control the building steps
class Chef {

    /* this is abstract builder. can only access inside chef class
     * Chef stores a reference to a builder object.
        The builder actually makes the pizza.
        Chef just tells it what step to do. so builder is the one who does work
     */
    private PizzaBuilder builder;

    //constructor takes a builder object as an argument and assigns it to the builder field. this allows the chef to use any concrete builder that extends PizzaBuilder, making it flexible and reusable for different types of pizzas.
    //this.builder refer the class variable and builder refer the parameter of the constructor
    Chef(PizzaBuilder builder) { this.builder = builder; }

    /* control the building process */
    Pizza constructPizza() {
        builder.buildDough();
        builder.buildSauce();
        builder.buildTopping();
        return builder.getPizza(); //finally return the pizza that was built by the builder
    }
}