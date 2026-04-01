package Structural.Flyweight;

// Concrete Flyweight: represents a reusable icon with intrinsic state.
public class FileIcon implements Icon {
    // Intrinsic state: shared across multiple uses, never changes.
    private String type;
    private String imageName;

    // Constructor: initializes intrinsic state.
    public FileIcon(String type, String imageName) {
        this.type = type;
        this.imageName = imageName;
    }

    // draw() method accepts extrinsic state (position) as parameters.
    // Extrinsic state is passed at runtime and not stored in the object.
    @Override
    public void draw(int x, int y) {
        System.out.println("Drawing " + type + " icon at (" + x + ", " + y + ")");
    }
}
