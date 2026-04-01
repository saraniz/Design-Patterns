package Behavioral.ChainOfResponsibility;

/* this is a concrete handler class
 * it implements the SupportHandler interface and provides an implementation for handling requests of a specific type (in this case, BASIC priority).
 * If the request matches the handler's responsibility, it processes the request; otherwise, it passes the request to the next handler in the chain.
 */
public class Level1SupportHandler implements SupportHandler {
    private SupportHandler nextHandler;     // private SupportHandler nextHandler; → stores reference to next handler.


    // Set the next handler in the chain.
    public void setNextHandler(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    // nextHandler.handleRequest(request); → delegates request down the chain.
    public void handleRequest(Request request) {
        if (request.getPriority() == Priority.BASIC) {
            System.out.println("Level 1 Support handled the request.");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        }
    }
}
