package Creational.FactoryMethod;

// Concrete Factory: Email
// Overrides the abstract method and returns a specific product.
class EmailFactory extends NotificationFactory {
    // Overrides the factory method to return EmailNotification
    Notification createNotification() {
        return new EmailNotification();
    }
}
