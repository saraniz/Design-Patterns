package Creational.Singleton;

// Main
public class Main {
    public static void main(String[] args) {
        DatabaseConnectionManager db1 = DatabaseConnectionManager.getInstance();
        DatabaseConnectionManager db2 = DatabaseConnectionManager.getInstance();

        db1.query("SELECT * FROM users");

        System.out.println(db1 == db2); // true, same instance
    }
}