package Structural.Composite;

import java.util.ArrayList;
import java.util.List;

// This is the composite class. 
/* • Is a container for other components
    • Can store leaf objects or other composites
    • Performs operations by delegating to its children

    When a composite receives a request, it forwards it to all children. */
public class Directory extends FileSystemComponent {
    private String name;

    // List to hold child components (files and subdirectories).Means list can store only FileSystemComponent objects
    private List<FileSystemComponent> components = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    // Method to add a child component (file or subdirectory) to this directory.
    public void addComponent(FileSystemComponent component) {
        components.add(component);
    }

    @Override
    public void display() {
        System.out.println("Directory: " + name);
        for (FileSystemComponent component : components) {
            component.display();
        }
    }
}
