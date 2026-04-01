package Behavioral.Command;

/* this is invoker(caller)
 * The invoker is responsible for initiating the request by calling the execute method on the command object. It does not know the details of how the command is executed or which receiver will handle the request. The invoker simply holds a reference to a command and calls its execute method when needed.
 * Triggers the command without knowing details.
 */
public class RemoteControl {
    private Command command; // Command: the command to be executed.

    // Allows setting the command at runtime.
    public void setCommand(Command command) {
        this.command = command;
    }

    // When the button is pressed, it executes the command.
    public void pressButton() {
        command.execute();
    }
}
