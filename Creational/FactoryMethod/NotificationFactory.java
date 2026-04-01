package Creational.FactoryMethod;

// Factory Abstract Class
// this is the abstract class that defines the factory method for creating notifications
// it declares the factory method that will be implemented by the concrete factories to create specific types of notifications
// no body in abstract classes concrete classes define it
// provide templates for creating products
abstract class NotificationFactory {
    // Factory method that will create Notification objects
    abstract Notification createNotification();
}
