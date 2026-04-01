package Structural.Bridge;

// Refined abstraction: a specific vehicle type that uses the bridge.
public class Car extends Vehicle {
    
    // Constructor calls parent constructor with the implementation.
    public Car(ProductionProcess productionProcess) {
        super(productionProcess);
    }
    
    @Override
    public void manufacture() {
        // Delegating to the implementation through the bridge.
        productionProcess.produce();
        productionProcess.assemble();
    }
}
