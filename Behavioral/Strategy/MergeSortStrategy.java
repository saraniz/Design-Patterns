package Behavioral.Strategy;

/* this is the concrete strategy class
 * it implements the sorting algorithm defined in the strategy interface (SortingStrategy).
 * In this case, it provides an implementation for the merge sort algorithm.
 */
public class MergeSortStrategy implements SortingStrategy {
    public void sort(int[] array) {
        System.out.println("Merge Sort");
    }
}
