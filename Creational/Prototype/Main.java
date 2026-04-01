package Creational.Prototype;

public class Main {
    
      public static void main(String[] args) {

        //create original object and clone it
        Circle redCircle = new Circle("Red");

        //• (Circle) converts it back to Circle type (type casting)
        Circle clonedCircle = (Circle) redCircle.clone();
        clonedCircle.draw();
    }
}
