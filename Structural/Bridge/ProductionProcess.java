package Structural.Bridge;

// Implementor interface: defines operations for production and assembly.
// The Bridge pattern decouples abstraction (Vehicle) from implementation (ProductionProcess).
public interface ProductionProcess {
    // Abstract method for production step.
    void produce();
    
    // Abstract method for assembly step.
    void assemble();
}
