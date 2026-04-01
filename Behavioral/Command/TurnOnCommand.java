package Behavioral.Command;

// Concrete Command: implements the Command interface and defines the binding between a Receiver object and an action.
//Encapsulates a request (turn ON device).
public class TurnOnCommand implements Command {
    private Device device; // Receiver: the object that performs the actual action when the command is executed.

    // Constructor to initialize the command with the receiver (device).
    public TurnOnCommand(Device device) {
        this.device = device;
    }

    // When the command is executed, it calls the appropriate method on the receiver to perform the action.
    public void execute() {
        device.turnOn();
    }
}
