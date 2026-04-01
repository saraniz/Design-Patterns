# Decorator Pattern

## What is Decorator?

Decorator is a structural design pattern that lets you add new behavior to an object dynamically by wrapping it in decorator classes.

Instead of changing the original class, you build layers around it.

## Purpose

- Add features without modifying existing classes
- Keep classes focused on one responsibility
- Combine behaviors in different orders
- Avoid creating many subclasses for every combination

## This Folder Example

This example models coffee customization.

- `Coffee` is the common interface
- `PlainCoffee` is the base object
- `CoffeeDecorator` is the abstract wrapper
- `MilkDecorator` adds milk details and cost
- `SugarDecorator` adds sugar details and cost

## How It Works

1. Start with `PlainCoffee`
2. Wrap with one or more decorators
3. Each decorator updates description and cost
4. Client still uses the `Coffee` interface

## Example Composition

- `new PlainCoffee()`
- `new MilkDecorator(coffee)`
- `new SugarDecorator(coffee)`

Final result becomes:
- Description: `Plain Coffee, Milk, Sugar`
- Cost: `2.7`
