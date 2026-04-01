package Behavioral.Mediator;

// Purpose: Concrete mediator that coordinates airplane communications.
// Syntax: Acts as hub; all colleagues communicate through it, not directly.
public class AirportControlTower implements AirTrafficControlTower {
    
    // Purpose: Process takeoff request and coordinate with requesting airplane.
    @Override
    public void requestTakeoff(Airplane airplane) {
        // Logic: Mediator decides and notifies the airplane.
        airplane.notifyAirTrafficControl("Requesting takeoff clearance.");
    }

    // Purpose: Process landing request and coordinate with requesting airplane.
    @Override
    public void requestLanding(Airplane airplane) {
        // Logic: Mediator decides and notifies the airplane.
        airplane.notifyAirTrafficControl("Requesting landing clearance.");
    }
}
