# Object Pool Pattern

## What is Object Pool?

Object Pool is a pattern that manages a **pool (collection) of reusable objects**. Instead of creating and destroying objects constantly, it borrows them from a pool and returns them when done.

Think of it like a library: Don't buy a book every time you want to read. Borrow from library, return it, next person borrows the same book.

## Purpose

- **Reuse expensive objects**: Creating objects is expensive (database connections, worker threads, etc).
- **Avoid constant creation/destruction**: Pool keeps objects alive and ready to use.
- **Better performance**: Borrowing from pool is faster than creating new.
- **Control resource usage**: Pool has fixed size, prevents resource exhaustion.
- **Thread-safe**: Multiple clients can safely borrow and return.

## How It Works

1. **Create Pool**: Pre-create a fixed number of objects (connections, workers, etc).
2. **Store in List**: Keep them available in a list.
3. **Borrow**: Client asks for object, pool gives one and removes from available list.
4. **Use**: Client uses the borrowed object.
5. **Return**: Client returns object back to pool, makes it available again.

```
Start: Pool has 5 connections [C1, C2, C3, C4, C5] (available)

Client1 borrows: Pool gives C1 → [C2, C3, C4, C5]
Client2 borrows: Pool gives C2 → [C3, C4, C5]

Client1 returns C1: Pool adds back → [C3, C4, C5, C1]
Client3 borrows: Pool gives C3 → [C4, C5, C1]
```

## The Exercise Code: ConnectionPool

**What it does:**
- Creates a pool of database connections (fixed size).
- Clients borrow connections when needed.
- Clients return connections when done.
- Connections are reused by other clients.

**Code breakdown:**
- `ConnectionPool` → manages the pool of connections
- `available list` → stores all available connections
- `borrowConnection()` → gives one connection to client (removes from pool)
- `returnConnection()` → client returns it (adds back to pool)
- `synchronized` → ensures thread-safe (multiple clients at same time don't break)

**Why this example:**
Database connections are expensive. Creating 1000 connections when 10 are enough wastes memory. Pool keeps 10 connections, reuses them: Client A borrows, uses, returns. Client B borrows same connection. Repeat.

## Real-World Use Cases

- **Database connections**: Pool of connections borrowed by queries.
- **Thread pools**: Pool of worker threads doing tasks.
- **Memory buffers**: Pool of memory blocks reused for I/O operations.
- **Worker processes**: Pool of workers handling tasks.
- **Graphics rendering**: Pool of reusable graphics objects.

## Execution Timeline

```
borrowConnection() removes from pool (makes unavailable)
   ↓ Client uses connection
returnConnection() adds back to pool (makes available)
```

## Key Benefits

- Less garbage collection overhead (objects not constantly destroyed)
- Predictable performance (no sudden object creation delays)
- Limited resource usage (fixed pool size prevents resource exhaustion)
- Thread-safe access (synchronized methods prevent race conditions)
