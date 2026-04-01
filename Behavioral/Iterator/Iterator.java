package Behavioral.Iterator;

// Purpose: Defines traversal behavior for iterating over a collection.
// Syntax: Generic interface `<T>` allows this iterator to work with any data type.
public interface Iterator<T> {

    // Purpose: Checks whether more elements are available.
    boolean hasNext();

    // Purpose: Returns the next element in iteration sequence.
    T next();
}
