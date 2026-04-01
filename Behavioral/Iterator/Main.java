package Behavioral.Iterator;

import java.util.ArrayList;
import java.util.List;

// Purpose: Demonstrates Iterator pattern by summing employee salaries.
public class Main {
    public static void main(String[] args) {

        // Syntax: `List<Employee>` ensures only Employee objects are stored.
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Alice", 50000));
        employees.add(new Employee("Bob", 60000));
        employees.add(new Employee("Charlie", 70000));

        // Purpose: Company is aggregate; it creates iterator for traversal.
        Company company = new Company(employees);
        Iterator<Employee> iterator = company.createIterator();

        double totalSalary = 0;

        // Purpose: Traverse employees without exposing collection internals.
        while (iterator.hasNext()) {
            totalSalary += iterator.next().getSalary();
        }

        System.out.println("Total salary: " + totalSalary);
    }
}
