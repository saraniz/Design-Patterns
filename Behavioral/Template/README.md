# Template Method Pattern

This folder demonstrates the Template Method design pattern where algorithm structure is defined in base class with customizable steps in subclasses.

## Files

- `BeverageMaker.java` — Abstract class defining template method
- `TeaMaker.java`, `CoffeeMaker.java` — Concrete subclasses implementing abstract steps
- `Main.java` — Client demonstrating algorithm variation

## Key Concept

Define the skeleton of an algorithm in a base class, letting subclasses override specific steps without changing the algorithm's structure.
