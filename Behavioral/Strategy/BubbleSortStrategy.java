package Behavioral.Strategy;

/* this is the concrete strategy class
 * it implements the sorting algorithm defined in the strategy interface (SortingStrategy).
 * In this case, it provides an implementation for the bubble sort algorithm.
 */
public class BubbleSortStrategy implements SortingStrategy {

    public void sort(int[] array) {
        System.out.println("Bubble Sort");
    }
    
}
