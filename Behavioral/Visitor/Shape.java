package Behavioral.Visitor;

// Purpose: Element interface defines the contract for accepting visitors.
// Syntax: `accept()` method allows external algorithms to operate without modifying structure.
public interface Shape {
    
    // Purpose: Accept a visitor to perform operations on this shape.
    void accept(ShapeVisitor visitor);
}
