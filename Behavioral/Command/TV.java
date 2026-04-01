package Behavioral.Command;

/* this is reciever 
 * Performs the actual operation.
 * In this case, it represents a TV that can be turned on and off. The TV class has methods to perform these actions, and the commands will call these methods when executed.
 * 
 */
public class TV implements Device {
    public void turnOn() {
        System.out.println("TV ON");
    }

    public void turnOff() {
        System.out.println("TV OFF");
    }
}
