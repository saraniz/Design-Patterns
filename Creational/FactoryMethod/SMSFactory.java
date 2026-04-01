package Creational.FactoryMethod;

// Concrete Factory: SMS
//Overrides the abstract method and returns a specific product.
class SMSFactory extends NotificationFactory {
    // Overrides the factory method to return SMSNotification
    Notification createNotification() {
        return new SMSNotification();
    }
}
