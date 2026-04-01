package Behavioral.Command;

/**
 * Defines a common method for all commands.
 * Each concrete command will implement this interface and provide its own implementation of the execute method.
 */
public interface Command {

    void execute();
}
