package Behavioral.Mediator;

// Purpose: Client code demonstrating the Mediator pattern.
public class MediatorAirplaneExample {
    public static void main(String[] args) {
        // Create the central mediator (control tower).
        AirTrafficControlTower controlTower = new AirportControlTower();

        // Create two airplanes that communicate only through the mediator.
        Airplane airplane1 = new CommercialAirplane(controlTower);
        Airplane airplane2 = new CommercialAirplane(controlTower);

        // Airplanes send requests; mediator coordinates.
        airplane1.requestTakeoff();
        airplane2.requestLanding();
    }
}
