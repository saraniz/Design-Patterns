# Chain of Responsibility Pattern

This folder demonstrates the Chain of Responsibility design pattern where a request is passed through a chain of handlers, each deciding whether to process it or pass it along.

## Files

- `SupportHandler.java` — Base handler interface/abstract class
- `Level1SupportHandler.java`, `Level2SupportHandler.java`, `Level3SupportHandler.java` — Concrete handlers
- `Request.java` — Request object
- `Main.java` — Client demonstrating request flow through chain

## Key Concept

Decouple sender and receiver by passing requests through a chain of handlers where each handler can either process the request or pass it to the next handler.
