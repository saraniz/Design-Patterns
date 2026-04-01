package Creational.Builder;

public class Pizza {
    
    //only accessible by this class
    private String dough, sauce, topping;

    //define setters for the pizza attributes
    public void setDough(String dough) { this.dough = dough; }
    public void setSauce(String sauce) { this.sauce = sauce; }
    public void setTopping(String topping) { this.topping = topping; }

    //convert the pizza attributes to a string for display
    public String toString() { return dough + ", " + sauce + ", " + topping; }
}
