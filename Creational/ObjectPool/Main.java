package Creational.ObjectPool;

public class Main {
    public static void main(String[] args) {
        //create a pool with 2 connections
        ConnectionPool pool = new ConnectionPool(2);

        // borrow a connection and use it
        //Connection is the type of the object we want to reuse. We borrow a connection from the pool and call its connect() method to simulate using it.
        Connection c1 = pool.borrowConnection();
        c1.connect();

        //return the connection
        pool.returnConnection(c1);
    }
}
