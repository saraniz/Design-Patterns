package Behavioral.Visitor;

// Purpose: Concrete element representing a triangle shape.
public class Triangle implements Shape {
    
    // Purpose: Triangle dimensions used by visitors for calculations.
    double base = 3;
    double height = 6;

    // Purpose: Accept visitor and let it operate on triangle-specific data.
    @Override
    public void accept(ShapeVisitor visitor) {
        visitor.visit(this);
    }
}
