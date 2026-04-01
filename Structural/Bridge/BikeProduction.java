package Structural.Bridge;

// Concrete implementor: specific production process for bikes.
public class BikeProduction implements ProductionProcess {
    
    @Override
    public void produce() {
        System.out.print("Bike Produced");
    }
    
    @Override
    public void assemble() {
        System.out.println(" And Assembled");
    }
}
