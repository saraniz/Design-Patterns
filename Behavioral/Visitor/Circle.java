package Behavioral.Visitor;

// Purpose: Concrete element representing a circle shape.
public class Circle implements Shape {
    
    // Purpose: Circle dimension used by visitors for calculations.
    double radius = 5;

    // Purpose: Accept visitor and let it operate on circle-specific data.
    @Override
    public void accept(ShapeVisitor visitor) {
        visitor.visit(this);
    }
}
