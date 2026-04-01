package Creational.FactoryMethod;

// Concrete Product: Email
// this is concrete class that implements the Notification interface and provides the specific implementation for email notifications
// these are the actual classes that will be created by the factory method and used by the client code to send notifications
class EmailNotification implements Notification {
    // Implements the notifyUser method for email
    public void notifyUser() {
        System.out.println("Sending Email Notification");
    }
}
