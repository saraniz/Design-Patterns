package Behavioral.ChainOfResponsibility;

// Request: represents the request that will be processed by the handlers in the chain. It contains information about the request, such as its priority.
public class Request {
    private Priority priority;   // private Priority priority; → stores the priority of the request.

    // Constructor to initialize the request with a specific priority.
    public Request(Priority priority) {
        this.priority = priority;
    }

    // Getter method to retrieve the priority of the request.
    public Priority getPriority() {
        return priority;
    }
}
// Priority: an enumeration that defines different levels of priority for requests (e.g., BASIC, INTERMEDIATE, CRITICAL). This helps handlers determine whether they can process a request or need to pass it along the chain.
enum Priority {
    BASIC, INTERMEDIATE, CRITICAL
}