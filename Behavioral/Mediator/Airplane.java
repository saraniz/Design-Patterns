package Behavioral.Mediator;

// Purpose: Colleague interface defines operations for objects that communicate through a mediator.
// Syntax: All colleagues implement this to ensure consistent communication protocol.
public interface Airplane {
    
    // Purpose: Request permission to take off through the mediator.
    void requestTakeoff();

    // Purpose: Request permission to land through the mediator.
    void requestLanding();

    // Purpose: Receive notifications from the mediator.
    void notifyAirTrafficControl(String message);
}
