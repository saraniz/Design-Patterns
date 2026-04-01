package Structural.Bridge;

// Concrete implementor: specific production process for cars.
public class CarProduction implements ProductionProcess {
    
    @Override
    public void produce() {
        System.out.print("Car Produced");
    }
    
    @Override
    public void assemble() {
        System.out.println(" And Assembled");
    }
}
