package Structural.Bridge;

// Abstraction: Vehicle that uses a ProductionProcess implementation.
// This class holds a reference (bridge) to the implementation interface.
public abstract class Vehicle {
    // Composition: instead of inheritance, we use a reference to ProductionProcess.
    // This allows changing the implementation at runtime.
    protected ProductionProcess productionProcess;
    
    // Constructor: receives the concrete implementation.
    public Vehicle(ProductionProcess productionProcess) {
        this.productionProcess = productionProcess;
    }
    
    // Abstract method: refined abstraction delegates to implementation.
    public abstract void manufacture();
}
