package Behavioral.Iterator;

// Purpose: Represents an employee domain object used in iteration.
public class Employee {
    private String name;
    private double salary;

    // Purpose: Initializes employee properties.
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Purpose: Exposes salary for business logic calculations.
    public double getSalary() {
        return salary;
    }

    // Purpose: Optional read access to name.
    public String getName() {
        return name;
    }
}
