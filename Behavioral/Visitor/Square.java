package Behavioral.Visitor;

// Purpose: Concrete element representing a square shape.
public class Square implements Shape {
    
    // Purpose: Square dimension used by visitors for calculations.
    double side = 4;

    // Purpose: Accept visitor and let it operate on square-specific data.
    @Override
    public void accept(ShapeVisitor visitor) {
        visitor.visit(this);
    }
}
