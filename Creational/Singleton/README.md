# Singleton Pattern

## What is Singleton?

Singleton is a design pattern that makes sure only **one object** of a class exists in the whole application. No matter how many times you ask for it, you always get the same object.

## Purpose

- **Control one shared resource**: Only one database connection, one config file, one logger for the app.
- **Save memory**: Instead of creating many objects, create only one and reuse it.
- **Prevent conflicts**: If multiple objects change the same resource, they might clash. One object means no clashes.

## How It Works

1. **Private Constructor**: No one can call `new ClassName()` from outside.
2. **Static Variable**: Holds the single object at class level (shared by all).
3. **Static getInstance() Method**: Check if object exists. If not, create it. If yes, return the same one.

```
First call: instance = null → create new object → return it
Second call: instance exists → return same object
Third call: instance exists → return same object
```

## The Exercise Code: DatabaseConnectionManager

**What it does:**
- Creates a database connection manager that only one instance exists.
- Prevents creating multiple database connections (waste of resources).
- All parts of the app share the same connection.

**Code breakdown:**
- `private static DatabaseConnectionManager instance;` → holds the one object
- `private DatabaseConnectionManager()` → constructor is private, no outside creation
- `getInstance()` → gives you the object (creates if first time, returns same if already exists)
- `query(String sql)` → runs SQL using the shared connection

**Why this example:**
Database connections are expensive to create. Having many connections can crash the app. Singleton ensures only one connection exists and everyone uses it.

## Real-World Use Cases

- Database connections
- Logger (one logger for whole app)
- Configuration files (one config for all)
- Thread pools (one pool shared by all)
- Print spooler (one printer for many users)
