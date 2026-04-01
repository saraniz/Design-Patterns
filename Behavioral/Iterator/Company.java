package Behavioral.Iterator;

import java.util.List;

// Purpose: Concrete aggregate that holds employees.
// It hides collection internals and exposes traversal through iterator creation.
public class Company implements Aggregate<Employee> {
    private List<Employee> employees;

    // Purpose: Initializes the company with employee data.
    public Company(List<Employee> employees) {
        this.employees = employees;
    }

    // Purpose: Returns a concrete iterator for employee traversal.
    @Override
    public Iterator<Employee> createIterator() {
        return new EmployeeIterator(employees);
    }
}
