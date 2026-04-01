package Behavioral.Strategy;

/**
 * this is strategy interface, it defines a common interface for all sorting algorithms.
 * Each concrete strategy (sorting algorithm) will implement this interface and provide its own implementation of the
 Defines a common method that all sorting algorithms must follow.
 */
public interface SortingStrategy {

    // Method signature for sorting an array of integers.
    // Any class that implements SortingStrategy must provide an implementation for this method.
    void sort(int[] array);
    
}
