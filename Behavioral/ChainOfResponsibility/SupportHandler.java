package Behavioral.ChainOfResponsibility;

/**
 * Defines a common interface for all handlers in the chain.
    handleRequest(Request request) → process or pass the request
    setNextHandler(SupportHandler nextHandler) → set the next handler in the chain
    
    Syntax Notes
    interface → a blueprint, cannot create objects directly.
    Methods have no body (implementation comes in concrete classes).
 */
public interface SupportHandler {

    void handleRequest(Request request);
    void setNextHandler(SupportHandler nextHandler);
}
