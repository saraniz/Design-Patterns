# Builder Pattern

## What is Builder?

Builder is a design pattern that builds complex objects **step by step** instead of creating them all at once. Instead of a constructor with many parameters, you add parts one piece at a time.

Think of it like building a pizza: first add dough, then add sauce, then add toppings. Not: `new Pizza(dough, sauce, topping)`.

## Purpose

- **Easy to build complex objects**: Add parts one by one in any order.
- **Readable code**: `builder.setDough(...).setSauce(...).setTopping(...)` is clearer than `new Pizza(a, b, c, d, e, f)`.
- **Optional parts**: Add only what you need. Don't worry about parameters you're not using.
- **Avoid long parameter lists**: No more constructors with 10 parameters.
- **Flexibility**: Same builder can create different versions of an object.

## How It Works

1. **Product Class**: The complex object being built (Pizza).
2. **Builder Class**: Has methods to set each part (`setDough()`, `setSauce()`, `setTopping()`).
3. **Step-by-step construction**: Call builder methods one by one.
4. **Final build**: Call `build()` to get the complete object.

```
builder.setDough("Thin Crust")
       .setSauce("Tomato")
       .setTopping("Cheese")
       .build();  // Returns complete Pizza
```

## The Exercise Code: PizzaBuilder

**What it does:**
- Builds different types of pizzas using a builder pattern.
- Pizza class has dough, sauce, and topping.
- PizzaBuilder helps you set these properties one by one.
- MargheritaBuilder creates a Margherita pizza specifically.

**Code breakdown:**
- `Pizza class` → the product being built (has dough, sauce, topping)
- `PizzaBuilder class` → base builder with setter methods
- `MargheritaBuilder extends PizzaBuilder` → specialized builder for Margherita
- `Main` → shows how to use builders to create pizzas

**Why this example:**
Creating a pizza with just a constructor would be: `new Pizza("Thin", "Tomato", "Cheese", "Oregano", ...)`. With builder, you just say what you want and ignore the rest. Much clearer.

## Real-World Use Cases

- **Building complex configuration objects**: DatabaseConfig, ServerConfig, AppConfig.
- **Building SQL queries**: SELECT builder, WHERE builder, JOIN builder step by step.
- **Creating UI dialogs**: Add title, then buttons, then content, then size.
- **Building JSON/XML documents**: Add elements one by one.
- **Creating complex documents**: PDF builder, HTML builder with multiple sections.

## Difference from Factory Method

| Factory Method | Builder |
|---|---|
| Creates object in one step | Creates object step by step |
| Fixed creation rules | Flexible, customizable construction |
| Returns ready-made product | Returns partially built object until finish() |
