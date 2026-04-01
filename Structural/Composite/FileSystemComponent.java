package Structural.Composite;

//this is the component class(base class)
/* 
It defines a common operation: display()
Both simple objects (files) and complex objects (directories) must implement it
This allows treating them uniformly

This is called the Component in the Composite pattern. */
public abstract class FileSystemComponent {
    public abstract void display();

}
