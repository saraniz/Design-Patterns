package Behavioral.ChainOfResponsibility;

// Concrete handler: implements the handler interface and processes requests it is responsible for. If it cannot handle the request, it passes it to the next handler in the chain.
public class Level2SupportHandler implements SupportHandler {
    private SupportHandler nextHandler;    // private SupportHandler nextHandler; → stores reference to next handler.

    public void setNextHandler(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public void handleRequest(Request request) {
        if (request.getPriority() == Priority.INTERMEDIATE) {
            System.out.println("Level 2 Support handled the request.");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        }
    }
}
