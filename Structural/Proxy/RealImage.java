package Structural.Proxy;

/**
 * RealSubject class that does the expensive work.
 * Syntax note: implements Image means this class must define display().
 */
public class RealImage implements Image {

    // private keeps the field accessible only inside this class.
    private String filename;

    // Constructor runs when object is created.
    public RealImage(String filename) {
        // this.filename refers to the current object's field.
        this.filename = filename;
        // Expensive operation is executed immediately in RealSubject.
        loadImageFromDisk();
    }

    // private helper method used internally by the class.
    private void loadImageFromDisk() {
        System.out.println("Loading image: " + filename);
    }

    // @Override indicates this method comes from the Image interface contract.
    @Override
    public void display() {
        System.out.println("Displaying image: " + filename);
    }
}
