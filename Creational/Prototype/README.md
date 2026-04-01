# Prototype Pattern

## What is Prototype?

Prototype is a pattern that **creates new objects by copying (cloning) an existing object** instead of creating from scratch. Like photocopier: instead of drawing a design, copy an existing design.

## Purpose

- **Create similar objects easily**: Copy an object and modify it (faster than creating from scratch).
- **Avoid expensive initialization**: Cloning is faster than calling complex constructor.
- **Create at runtime**: Create object types dynamically without knowing exact class.
- **Avoid subclassing**: Instead of creating many classes, clone one and modify.
- **Deep vs shallow copy**: Control how deep the clone goes.

## How It Works

1. **Prototype Interface**: Define `clone()` method.
2. **Concrete Prototypes**: Classes implement `clone()` to create a copy of themselves.
3. **Clone Object**: Call `clone()` on existing object to get a copy.
4. **Modify Copy**: Change properties of the clone if needed.

```
Original Circle: radius = 5

Clone it: newCircle = originalCircle.clone()
         → newCircle is exact copy with radius = 5

Modify clone: newCircle.radius = 10
             → originalCircle still has radius = 5
```

## The Exercise Code: Shape Prototype

**What it does:**
- Creates shapes (Circle) that can clone themselves.
- Shape interface defines `clone()` method.
- Circle implements clone() to create an exact copy.
- Main clones circles and modifies copies.

**Code breakdown:**
- `Shape interface` → defines `clone()` and `draw()` methods
- `Circle implements Shape` → has radius, implements clone() to copy itself
- `clone()` → returns a new Circle with same radius
- `Main` → creates circle, clones it, modifies clone (original unchanged)

**Why this example:**
Drawing 1000 circles with radius=5: Instead of creating 1000 new: `new Circle(5)`, just clone once: `circle.clone().clone().clone()...`. Cloning is faster.

## Real-World Use Cases

- **Copy documents**: Duplicate existing document with same formatting.
- **Game objects**: Clone player character to create enemy with same properties.
- **UI elements**: Clone existing button to create another with slight modifications.
- **Configuration objects**: Clone existing config, modify for new environment.
- **Undo/Redo**: Clone object state before modification, restore if user presses undo.

## Shallow vs Deep Copy

| Shallow Copy | Deep Copy |
|---|---|
| Copy object, but shared references | Copy object and all inner objects |
| Changes to inner objects affect both | Changes only affect the copy |
| Faster | Slower but safer |

## Difference from Singleton

| Singleton | Prototype |
|---|---|
| One object for whole app | Many copies of object |
| Same instance always | New instances from cloning |
| Single creation | Multiple clones |
