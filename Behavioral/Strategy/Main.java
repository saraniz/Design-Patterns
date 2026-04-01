package Behavioral.Strategy;

// client code to demonstrate the Strategy pattern
public class Main {
    public static void main(String[] args) {

        // Create a sorting context and set the strategy to BubbleSortStrategy.
        SortingContext context = new SortingContext(new BubbleSortStrategy());
        context.performSort(new int[]{5,2,1});

        // Change strategy to MergeSortStrategy at runtime.
        context.setStrategy(new MergeSortStrategy());
        context.performSort(new int[]{9,3,7});
    }
}
