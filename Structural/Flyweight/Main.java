package Structural.Flyweight;

// Client code: demonstrates Flyweight pattern.
// Multiple objects request icons from factory, but the factory returns cached instances.
public class Main {
    public static void main(String[] args) {
        IconFactory factory = new IconFactory();

        // Request file icon 1: factory creates and caches it.
        Icon file1 = factory.getIcon("file");
        file1.draw(100, 100);  // Extrinsic state (position) passed at runtime.

        // Request file icon 2: factory returns the cached instance (same object as file1).
        Icon file2 = factory.getIcon("file");
        file2.draw(150, 150);  // Different position, same flyweight object.

        // Request folder icon: factory creates and caches a new flyweight.
        Icon folder1 = factory.getIcon("folder");
        folder1.draw(200, 200);
    }
}
