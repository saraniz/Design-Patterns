package Behavioral.Iterator;

// Purpose: Defines a contract for objects that can create iterators.
// Syntax: Generic interface `<T>` keeps aggregate and iterator type-safe.
public interface Aggregate<T> {

    // Purpose: Factory method that returns an iterator for this collection.
    Iterator<T> createIterator();
}
