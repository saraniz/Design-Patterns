# Command Pattern

This folder demonstrates the Command design pattern where requests are encapsulated as objects, allowing parametrization and queuing of requests.

## Files

- `Command.java` — Command interface
- `Device.java` — Receiver interface
- `TurnOnCommand.java` — Concrete command
- `TV.java` — Concrete receiver
- `RemoteControl.java` — Invoker
- `Main.java` — Client demonstrating command execution

## Key Concept

Encapsulate requests as objects so clients can parametrize different requests, queue them, and support undoable operations.
