package Creational.Prototype;

/**
 *Interface provide blueprint of methods.this interface mean
 "Any shape must know how to clone itself and draw itself.”
 */
public interface Shape {

    //Method that returns a copy of an object
    Shape clone(); //method to clone the shape
    void draw(); //method to draw the shape
}
