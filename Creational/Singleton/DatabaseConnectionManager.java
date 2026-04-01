package Creational.Singleton;

/* Exercise:
    Create a DatabaseConnectionManager that connects to a database.
    Ensure only one connection object exists in the application. */ 

import java.sql.Connection;

public class DatabaseConnectionManager {

    //static mean this belongs to the class, not to any instance/object of the class. privat mean outside classes cannot access this
    //this store the single instance/object of the DatabaseConnectionManager class that will be shared across the application.
    //if this is not static then the class can have multiple objects which break the singleton pattern
    private static DatabaseConnectionManager instance;
    private Connection connection; //this store the actual database connection object that will be used to interact with the database. private mean only tthis cass can access it

    /*this is the constructor of the DatabaseConnectionManager class. 
    It is private to prevent external instantiation, ensuring that only one instance 
    can be created through the getInstance() method. Inside the constructor, 
    we simulate connecting to a database by printing a message. No other classes can call new DatabaseConnectionManager() directly*/
    private DatabaseConnectionManager() {
        // Simulate database connection
        System.out.println("Connecting to the database...");
    }

    /* This method eeturn the single database connection object that created..if object is not created
     * then create new one, if it is exist then return theexisting one */
    public static DatabaseConnectionManager getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionManager();
        }
        return instance;
    }

    public void query(String sql) {
        System.out.println("Executing SQL: " + sql);
    }
}