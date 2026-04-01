package Behavioral.Visitor;

// Purpose: Visitor interface defines operations to perform on different element types.
// Syntax: Overloaded `visit()` methods allow type-specific operations.
public interface ShapeVisitor {
    
    // Purpose: Visit operation for Circle elements.
    void visit(Circle circle);

    // Purpose: Visit operation for Square elements.
    void visit(Square square);

    // Purpose: Visit operation for Triangle elements.
    void visit(Triangle triangle);
}
