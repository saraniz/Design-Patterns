package Creational.ObjectPool;

import java.util.ArrayList;
import java.util.List;

//store all available connections and manage their reuse. It creates a pool of connections and allows clients to borrow and return them.
public class ConnectionPool {

    //sttore all available connections and manage their reuse. It creates a pool of connections and allows clients to borrow and return them.
    private List<Connection> available = new ArrayList<>();
    
    /* Pre-creates a fixed number of connections (size).
       Adds them to the available list. */
    ConnectionPool(int size) { 
        for (int i=0;i<size;i++) 
        available.add(new Connection()); 
    }

    /* borrowConnection() gives a connection to the client.
        remove(0) → takes the first available connection.
        synchronized → ensures thread safety if multiple clients borrow at the same time. */
    synchronized Connection borrowConnection() { 
        return available.remove(0); 
    }

    /* Puts the connection back into the pool.
        Reusable for future requests. */
    synchronized void returnConnection(Connection c) { 
        available.add(c); 
    }
}
