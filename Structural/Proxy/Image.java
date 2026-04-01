package Structural.Proxy;

/**
 * Subject interface in Proxy pattern.
 * Syntax note: an interface declares a contract (method signatures) without implementation.
 */
public interface Image {

    // Any class implementing Image must provide display().
    void display();
}
