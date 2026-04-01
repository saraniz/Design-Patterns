package Structural.Proxy;

/**
 * Client code using the Proxy pattern.
 * Syntax note: variable type is the interface (Image), object is ProxyImage.
 */
public class Main {

    public static void main(String[] args) {

        Image image = new ProxyImage("example.jpg");

        // First call: Proxy creates RealImage, then displays it.
        image.display();

        // Second call: Proxy reuses cached RealImage and only displays.
        image.display();
    }
}
