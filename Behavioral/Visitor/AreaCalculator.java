package Behavioral.Visitor;

// Purpose: Concrete visitor that implements area calculation algorithm.
// Syntax: Overridden `visit()` methods contain type-specific logic.
public class AreaCalculator implements ShapeVisitor {
    
    // Purpose: Accumulate total area across all visited shapes.
    private double totalArea = 0;

    // Purpose: Visit operation for calculating circle area.
    // Syntax: `Math.PI * Math.pow(radius, 2)` implements circle area formula.
    @Override
    public void visit(Circle circle) {
        totalArea += Math.PI * Math.pow(circle.radius, 2);
    }

    // Purpose: Visit operation for calculating square area.
    // Syntax: `Math.pow(side, 2)` implements square area formula.
    @Override
    public void visit(Square square) {
        totalArea += Math.pow(square.side, 2);
    }

    // Purpose: Visit operation for calculating triangle area.
    // Syntax: `(base * height) / 2` implements triangle area formula.
    @Override
    public void visit(Triangle triangle) {
        totalArea += (triangle.base * triangle.height) / 2;
    }

    // Purpose: Return accumulated total area after all visits.
    public double getTotalArea() {
        return totalArea;
    }
}
