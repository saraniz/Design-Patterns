# Factory Method Pattern

## What is Factory Method?

Factory Method is a design pattern that creates objects **without telling which exact class to create**. Instead of saying "create EmailNotification", you say "create a notification" and the factory decides which type to make.

## Purpose

- **Hide creation logic**: Don't worry about which class to use, factory handles it.
- **Easy to add new types**: Add new notification types without changing existing code.
- **Less coupling**: Your code doesn't depend on concrete classes, just the interface.
- **Single responsibility**: Factory only creates objects, your code only uses them.

## How It Works

1. **Product Interface**: A common interface all products follow (like `Notification`).
2. **Concrete Products**: Different implementations (like `EmailNotification`, `SMSNotification`).
3. **Abstract Factory**: Base factory class with abstract method `createNotification()`.
4. **Concrete Factories**: Each factory creates one type of product.

```
Client Code: "Give me a notification"
  ↓
Factory: "Which factory? EmailFactory or SMSFactory?"
  ↓
EmailFactory: "I'll create EmailNotification"
  ↓
Returns: EmailNotification object
```

## The Exercise Code: NotificationFactory

**What it does:**
- Creates different types of notifications (Email, SMS).
- Each factory is responsible for creating one type.
- Client doesn't need to know about `new EmailNotification()` or `new SMSNotification()`.

**Code breakdown:**
- `Notification interface` → all notifications must have `notifyUser()` method
- `EmailNotification, SMSNotification` → concrete products implementing interface
- `NotificationFactory abstract class` → defines `abstract createNotification()`
- `EmailFactory, SMSFactory` → each implements factory to create their own type
- `Main client` → asks factory for notification, doesn't care what type

**Why this example:**
When your app grows, you might add PushNotification, SlackNotification, etc. With Factory Method, you only add new factory and product classes. The client code stays the same.

## Real-World Use Cases

- Creating different types of documents (PDF, Word, Excel).
- Creating different types of payments (CreditCard, PayPal, Apple Pay).
- Creating different types of databases (MySQL, PostgreSQL, SQLite).
- Creating different types of logs (File log, Database log, Email log).
- Creating different types of buttons in UI (WindowsButton, MacButton, LinuxButton).
