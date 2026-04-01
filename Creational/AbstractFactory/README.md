# Abstract Factory Pattern

## What is Abstract Factory?

Abstract Factory is a design pattern that creates **families of related objects** together. Instead of creating just one thing, it creates a whole set of things that work together.

Think of it like: Instead of "give me a button and a checkbox", you say "give me WINDOWS button and WINDOWS checkbox together" or "give me MAC button and MAC checkbox together".

## Purpose

- **Create consistent families**: All Windows components look and behave the same way together.
- **Easy to switch themes**: Change one factory to switch from Windows to Mac theme for whole app.
- **Prevent mismatches**: Don't accidentally mix Windows button with Mac checkbox.
- **Organize related objects**: Keep related products grouped together.

## How It Works

1. **Product Family**: Multiple interfaces (Button, Checkbox, etc.).
2. **Concrete Products**: Different implementations for each family (Windows, Mac versions).
3. **Abstract Factory**: One factory interface that creates multiple products.
4. **Concrete Factories**: Each factory creates a complete family of products.

```
Client: "I need a Windows UI. Give me button + checkbox"
  ↓
WindowsFactory: "I'll create WindowsButton + WindowsCheckbox"
  ↓
Returns: Both components that match Windows style

Client: "Now switch to Mac UI. Give me button + checkbox"
  ↓
MacFactory: "I'll create MacButton + MacCheckbox"
  ↓
Returns: Both components that match Mac style
```

## The Exercise Code: GUIFactory

**What it does:**
- Creates UI components (Button and Checkbox) for different operating systems.
- Windows factory creates Windows-style components.
- Mac factory creates Mac-style components.
- All components from one factory work together perfectly.

**Code breakdown:**
- `Button, Checkbox interfaces` → define what all buttons and checkboxes must have
- `WindowsButton, MacButton, WindowsCheckbox, MacCheckbox` → concrete products
- `GUIFactory interface` → defines `createButton()` and `createCheckbox()`
- `WindowsFactory, MacFactory` → each creates a complete set of Windows or Mac components
- `Main client` → asks for Windows factory or Mac factory, then creates both items from same factory

**Why this example:**
If you had 10 UI components (Button, Checkbox, TextField, Menu, etc.) and 3 platforms (Windows, Mac, Linux), you'd need 30 classes. But the client code stays simple: just ask for the right factory and create what you need.

## Real-World Use Cases

- **UI Themes**: Create button, checkbox, text box, menu all in Windows style OR all in Mac style.
- **Database products**: Create connection, statement, result set all for MySQL OR all for PostgreSQL.
- **Design systems**: Create colors, fonts, spacing all from light theme OR all from dark theme.
- **Document exporters**: Create PDF formatter, PDF images, PDF fonts all together.
- **Cross-platform apps**: Create system dialogs all for Windows OR all for Mac.

## Difference from Factory Method

| Factory Method | Abstract Factory |
|---|---|
| Creates **one type** of object | Creates **multiple related** objects |
| One interface, one product | One interface, multiple products |
| Example: NotificationFactory | Example: GUIFactory (Button + Checkbox) |
