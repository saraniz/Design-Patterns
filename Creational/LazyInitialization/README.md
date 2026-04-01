# Lazy Initialization Pattern

## What is Lazy Initialization?

Lazy Initialization is a pattern where you **create an object only when you first need it**, not when the program starts. This saves time and memory if the object is never used.

Think of it like: Don't load a heavy report file into memory until someone actually asks to see it.

## Purpose

- **Save memory**: Don't create expensive objects unless you use them.
- **Faster startup**: Program starts quickly because it doesn't load everything upfront.
- **Improve performance**: Delay expensive operations until necessary.
- **On-demand creation**: Create when first accessed, reuse afterwards.

## How It Works

1. **Object reference starts as null**: Not created yet.
2. **First access check**: When someone asks for it, check if null.
3. **Create if needed**: If null, create it now. If already exists, use it.
4. **Return object**: Give back the same object every time after creation.

```
First call: object = null → create it → return it
Second call: object exists → return same object (don't create again)
```

## The Exercise Code: ReportProxy

**What it does:**
- Creates a proxy (fake) for a heavy LargeReport object.
- When `displayReport()` is called, it checks if the real report exists.
- If not, creates it for the first time.
- Then displays the report.

**Code breakdown:**
- `ReportProxy` → proxy object that controls access to LargeReport
- `private LargeReport report` → starts as null (not created)
- `displayReport()` → checks if report exists:
  - If null: create `new LargeReport()`
  - If exists: use the existing one
- `report.display()` → shows the report

**Why this example:**
LargeReport might take 5 seconds to create and use 100MB memory. Why load it at program start? Load it only when the user actually clicks "show report". If they never click it, memory is saved.

## Real-World Use Cases

- **Loading heavy images**: Don't load image until it appears on screen.
- **Database connections**: Create connection only when first query runs.
- **Loading large files**: Don't read file into memory until needed.
- **Creating expensive objects**: Create complex analysis objects only when requested.
- **GUI components**: Load heavy UI components only when user views that screen.

## Similar Patterns

- **Proxy Pattern**: Controls access to an object (same idea, but more general).
- **Singleton**: Creates one object. Lazy Initialization creates when first needed.
- **Factory Method**: Both create objects, but Lazy waits until needed.
