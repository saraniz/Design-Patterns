package Behavioral.Command;

// Client: creates concrete command objects and sets their receiver.
public class Main {
    public static void main(String[] args) {

        // Create a receiver (TV) and a concrete command (TurnOnCommand) that binds the receiver to the action of turning on the TV.
        TV tv = new TV();

        // Create a command to turn on the TV.
        Command onCommand = new TurnOnCommand(tv);

        // Create an invoker (RemoteControl) and set the command to be executed when the button is pressed.
        RemoteControl remote = new RemoteControl();
        remote.setCommand(onCommand);

        remote.pressButton();
    }
}
