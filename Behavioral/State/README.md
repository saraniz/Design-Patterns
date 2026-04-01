# State Pattern

This folder demonstrates the State design pattern where object behavior changes based on its internal state.

## Files

- `VendingMachineState.java` — State interface
- `ReadyState.java`, `ProductSelectedState.java`, `PaymentPendingState.java`, `OutOfStockState.java` — Concrete states
- `VendingMachineContext.java` — Context managing state transitions
- `Main.java` — Client demonstrating state-based behavior

## Key Concept

Allow an object to alter its behavior when its internal state changes, appearing to change its class.
