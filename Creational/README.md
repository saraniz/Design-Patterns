# Creational Design Patterns

This folder contains examples of **Creational Design Patterns**. These patterns deal with **how objects are created** in an application.

## What are Creational Patterns?

Creational patterns provide solutions for creating objects in a controlled way. They help you:
- Create objects without specifying their exact classes
- Create objects step by step instead of all at once
- Reuse objects instead of constantly creating new ones
- Create objects only when needed
- Clone existing objects

## Patterns in This Folder

### 1. **Singleton**
- **Purpose**: Only one object of a class exists in the whole application
- **Use when**: You need one shared resource (database, logger, config)
- **Example**: DatabaseConnectionManager

### 2. **Factory Method**
- **Purpose**: Create objects of different types through a factory
- **Use when**: You have multiple product types and want to hide the creation logic
- **Example**: NotificationFactory (EmailNotification, SMSNotification)

### 3. **Abstract Factory**
- **Purpose**: Create families of related objects together
- **Use when**: You need to ensure objects from same family work together
- **Example**: GUIFactory (Windows and Mac UI components)

### 4. **Builder**
- **Purpose**: Build complex objects step by step
- **Use when**: Objects have many optional properties
- **Example**: PizzaBuilder (building pizza with different toppings)

### 5. **Lazy Initialization**
- **Purpose**: Create objects only when first needed
- **Use when**: Objects are expensive to create and might not be used
- **Example**: ReportProxy (creating heavy report on demand)

### 6. **Object Pool**
- **Purpose**: Reuse pool of objects instead of constantly creating new ones
- **Use when**: Creating objects is expensive (connections, threads)
- **Example**: ConnectionPool (managing database connections)

### 7. **Prototype**
- **Purpose**: Create new objects by cloning existing ones
- **Use when**: Creating similar objects is expensive
- **Example**: Shape (Circle cloning)

## Quick Comparison

| Pattern | When to Use | Key Idea |
|---|---|---|
| Singleton | Need one object for whole app | Only one instance |
| Factory Method | Have many object types | Hide creation logic |
| Abstract Factory | Need related families of objects | Create compatible sets |
| Builder | Building complex objects | Step by step construction |
| Lazy Initialization | Object is expensive and might not be needed | Create when first used |
| Object Pool | Creating objects is expensive | Reuse from pool |
| Prototype | Creating similar objects | Clone instead of create |

## File Structure

Each pattern has its own folder with:
- Java source files showing the implementation
- README.md explaining the pattern, purpose, and usage
- Main.java demonstrating the pattern in action

## How to Use This Folder

1. Read the README in each pattern's folder
2. Look at the Java source files
3. Understand how each pattern solves a specific problem
4. Find similar problems in your own code where you could apply these patterns
