package Behavioral.Visitor;

import java.util.*;

// Purpose: Client code demonstrating the Visitor pattern.
public class Main {
    public static void main(String[] args) {
        // Syntax: `List<Shape>` lets us store different shape types polymorphically.
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle());
        shapes.add(new Square());
        shapes.add(new Triangle());

        // Create a visitor that will perform area calculations.
        AreaCalculator calculator = new AreaCalculator();

        // Purpose: Iterate through all shapes and let visitor operate on each.
        // Syntax: `shape.accept(calculator)` invokes visitor's visit() for that shape type.
        for (Shape shape : shapes) {
            shape.accept(calculator);
        }

        System.out.println("Total area: " + calculator.getTotalArea());
    }
}
