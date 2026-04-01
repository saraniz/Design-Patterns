package Behavioral.Mediator;

// Purpose: Concrete colleague representing a commercial airplane.
// Syntax: Holds reference to mediator to communicate with other colleagues indirectly.
public class CommercialAirplane implements Airplane {
    
    // Purpose: Reference to mediator enables coordinated communication.
    private AirTrafficControlTower mediator;

    // Purpose: Inject mediator dependency during construction.
    public CommercialAirplane(AirTrafficControlTower mediator) {
        this.mediator = mediator;
    }

    // Purpose: Instead of talking directly to other airplanes, delegate to mediator.
    @Override
    public void requestTakeoff() {
        mediator.requestTakeoff(this);
    }

    @Override
    public void requestLanding() {
        mediator.requestLanding(this);
    }

    // Purpose: Receive coordination messages from mediator.
    @Override
    public void notifyAirTrafficControl(String message) {
        System.out.println("Commercial Airplane: " + message);
    }
}
