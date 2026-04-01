package Creational.FactoryMethod;

// Client
public class Main {
    public static void main(String[] args) {
        // Using the EmailFactory to create EmailNotification
        NotificationFactory factory = new EmailFactory();
        Notification notification = factory.createNotification();
        notification.notifyUser(); // Output: Sending Email Notification

        // Using the SMSFactory to create SMSNotification
        factory = new SMSFactory();
        notification = factory.createNotification();
        notification.notifyUser(); // Output: Sending SMS Notification
    }
}

// NotificationFactory factory = new EmailFactory();
// ```

// * **`NotificationFactory factory`** – creates a variable named `factory` of type `NotificationFactory` (the abstract factory type).
// * **`new EmailFactory()`** – creates a **specific factory** that makes Email notifications.
// * **Meaning:** “Make a factory that can produce Email notifications.”

// ---

// ```java
// Notification notification = factory.createNotification();
// ```

// * Calls the **factory method** `createNotification()` of the current factory (`EmailFactory`).
// * Returns a **Notification object** (in this case, `EmailNotification`).
// * **Meaning:** “Ask the factory to give me a notification object.”

// ---

// ```java
// notification.notifyUser();  // Output: Sending Email Notification
// ```

// * Calls the `notifyUser()` method on the product.
// * Prints **“Sending Email Notification”** because the object is an `EmailNotification`.
// * **Meaning:** “Send the notification using the object I got from the factory.”

// ---

// ```java
// factory = new SMSFactory();
// ```

// * Changes the factory to a **different concrete factory** (`SMSFactory`).
// * **Meaning:** “Now I want to make SMS notifications instead of Email.”

// ---

// ```java
// notification = factory.createNotification();
// ```

// * Calls `createNotification()` again, but this time the factory is `SMSFactory`.
// * Returns an `SMSNotification` object.
// * **Meaning:** “Ask the new factory to give me an SMS notification object.”

// ---

// ```java
// notification.notifyUser();  // Output: Sending SMS Notification
// ```

// * Calls `notifyUser()` on the new notification object (`SMSNotification`).
// * Prints **“Sending SMS Notification”**.
// * **Meaning:** “Send the SMS notification.”

// ---

// ### **In super simple words**

// 1. Make a factory that knows how to create Email notifications.
// 2. Ask the factory to make a notification.
// 3. Send it.
// 4. Switch to a factory that makes SMS notifications.
// 5. Ask it to make a notification.
// 6. Send it.

// ✅ The **main idea:** The client code never creates notifications directly; it **asks a factory to make them**, which is the essence of the Factory Method pattern.

