package Structural.Flyweight;

// Flyweight interface: defines shared behavior for lightweight objects.
public interface Icon {
    // Extrinsic state: position (passed at runtime, not stored).
    void draw(int x, int y);
}
