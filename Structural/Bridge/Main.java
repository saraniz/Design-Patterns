package Structural.Bridge;

// Client code: demonstrates the Bridge pattern.
// Client can use different vehicle types with different production processes.
public class Main {
    public static void main(String[] args) {
        // Create Car with CarProduction implementation (bridge).
        Vehicle car = new Car(new CarProduction());
        car.manufacture();  // Outputs: Car Produced And Assembled
        
        // Create Bike with BikeProduction implementation (bridge).
        Vehicle bike = new Bike(new BikeProduction());
        bike.manufacture();  // Outputs: Bike Produced And Assembled
    }
}
