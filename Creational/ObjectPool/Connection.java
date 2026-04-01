package Creational.ObjectPool;

//A simple object representing a connection (like a database connection).
// This is the object we want to reuse
public class Connection {
    void connect() { 
        System.out.println("Connected"); 
    }
}
