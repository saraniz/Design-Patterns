package Behavioral.Mediator;

// Purpose: Mediator interface defines centralized communication protocol.
// Syntax: All mediator implementations must manage colleague interactions.
public interface AirTrafficControlTower {
    
    // Purpose: Central authority approves or denies takeoff requests.
    void requestTakeoff(Airplane airplane);

    // Purpose: Central authority approves or denies landing requests.
    void requestLanding(Airplane airplane);
}
