package Creational.Prototype;

public class Circle implements Shape {
  
    private String color;

    //constructor called when creating a new circle object, it takes a color as an argument and assigns it to the color attribute of the circle
    Circle(String color) { this.color = color; }

    // Creates a new object with the same data as the current object.
    // So instead of building from scratch, we duplicate it.
    public Shape clone() { return new Circle(this.color); }
    public void draw() { System.out.println("Drawing a " + color + " circle"); }
    
}
