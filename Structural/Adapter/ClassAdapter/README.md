# Adapter Pattern - Class Adapter (Inheritance)

## What this example shows

This folder demonstrates the **Class Adapter** version of the Adapter Pattern.

In Java, this is done by:
- extending one existing class (adaptee)
- implementing one target interface

## Scenario

The new system expects UPI payments through `UpiPayment`, but the old system provides only card swipe functionality in `CreditCardMachine`.

The adapter bridges them by inheriting card functionality and exposing UPI-style behavior.

## Files

- `UpiPayment.java` - target interface expected by the client
- `CreditCardMachine.java` - old incompatible class (adaptee)
- `PaymentAdapter.java` - adapter (`extends CreditCardMachine` and `implements UpiPayment`)
- `Store.java` - client code using only the `UpiPayment` interface

## Flow

1. Client creates `PaymentAdapter` as `UpiPayment`
2. Client calls `payViaUpi(amount)`
3. Adapter delegates to inherited `swipeCard(amount)`
4. Payment is processed using old credit card logic

## Expected Output

Paid 2500.0 using Credit Card
