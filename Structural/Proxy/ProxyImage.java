package Structural.Proxy;

/**
 * Proxy class controls access to RealImage.
 * Syntax note: this class also implements Image so client can use it transparently.
 */
public class ProxyImage implements Image {

    // Initially null so RealImage is not created upfront.
    private RealImage realImage = null;
    private String filename;

    public ProxyImage(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        // Lazy initialization: create RealImage only on first display() call.
        if (realImage == null) {
            realImage = new RealImage(filename);
        }

        // Delegate to the real object.
        realImage.display();
    }
}
