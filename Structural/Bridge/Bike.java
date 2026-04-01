package Structural.Bridge;

// Refined abstraction: another vehicle type using the same bridge pattern.
public class Bike extends Vehicle {
    
    // Constructor calls parent constructor with the implementation.
    public Bike(ProductionProcess productionProcess) {
        super(productionProcess);
    }
    
    @Override
    public void manufacture() {
        // Delegating to the implementation through the bridge.
        productionProcess.produce();
        productionProcess.assemble();
    }
}
