package Creational.FactoryMethod;

// Concrete Product: SMS
// another concrete class that implements the Notification interface and provides the specific implementation for SMS notifications
// these are the actual classes that will be created by the factory method and used by the client
class SMSNotification implements Notification {
    // Implements the notifyUser method for SMS
    public void notifyUser() {
        System.out.println("Sending SMS Notification");
    }
}
