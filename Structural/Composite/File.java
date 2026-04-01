package Structural.Composite;

/* Leaf node. Represents an individual object in the hierarchy.
 * A file cannot contain other components
    It only implements the base behavior
    This is called a Leaf node

    Think of it as the "end" of a tree branch.
 * 
 */
public class File extends FileSystemComponent {
   private String name;
    private int size;

    //constructor to initialize file name and size.called when creating a new file object
    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    // Implementation of the display method for a file. It prints the file's name and size.
    @Override
    public void display() {
        System.out.println("File: " + name + " (" + size + " bytes)");
    }
    
}
