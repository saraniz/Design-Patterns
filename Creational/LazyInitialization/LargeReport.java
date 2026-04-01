package Creational.LazyInitialization;

/* Constructor prints a message to simulate heavy loading.
    display() prints report content.
    Purpose: The real object that does the work. */
public class LargeReport {
    LargeReport() { System.out.println("Loading large report..."); }
    void display() { System.out.println("Displaying report"); }
}
