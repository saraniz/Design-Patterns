package Behavioral.Command;

// Receiver: the object that performs the actual action when the command is executed.
public interface Device {
    void turnOn();
    void turnOff();
}
