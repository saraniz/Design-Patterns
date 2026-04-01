package Behavioral.ChainOfResponsibility;

public class Main {
    public static void main(String[] args) 
    {  
        // Create the chain of handlers: Level 1 -> Level 2 -> Level 3
        SupportHandler level1 = new Level1SupportHandler();
        SupportHandler level2 = new Level2SupportHandler();
        SupportHandler level3 = new Level3SupportHandler();

        // Create a Level 3 handler (not shown in the snippets, but it would be similar to Level 1 and Level 2).
        level1.setNextHandler(level2);
        level2.setNextHandler(level3);

        Request r1 = new Request(Priority.BASIC);
        Request r2 = new Request(Priority.INTERMEDIATE);
        Request r3 = new Request(Priority.CRITICAL);

        level1.handleRequest(r1);
        level1.handleRequest(r2);
        level1.handleRequest(r3);
    }
}
