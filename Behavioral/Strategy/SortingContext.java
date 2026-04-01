package Behavioral.Strategy;

/* this is context class
 * it maintains a reference to a strategy object and is responsible for executing the 
 * sorting algorithm defined by the strategy.
 * This class uses a strategy, but does not implement it.
 */
public class SortingContext {
    /*Reference variable of interface type
    Can store ANY object that implements SortingStrategy */
    private SortingStrategy strategy;

    // Constructor to initialize the context with a specific strategy.
    public SortingContext(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    // Allows changing strategy at runtime.
    public void setStrategy(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    // Executes the sorting algorithm defined by the current strategy.
    //Calls method of current strategy
    // Delegates work instead of implementing it
    public void performSort(int[] array) {
        strategy.sort(array);
    }
}
