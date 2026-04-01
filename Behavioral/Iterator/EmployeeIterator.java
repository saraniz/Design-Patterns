package Behavioral.Iterator;

import java.util.List;
import java.util.NoSuchElementException;

// Purpose: Concrete iterator that traverses a list of employees.
public class EmployeeIterator implements Iterator<Employee> {

    // Purpose: Tracks current position during traversal.
    private int currentIndex = 0;

    // Purpose: Underlying collection to iterate over.
    private List<Employee> employees;

    // Purpose: Injects the collection this iterator will traverse.
    public EmployeeIterator(List<Employee> employees) {
        this.employees = employees;
    }

    // Purpose: Returns true if an unread element still exists.
    @Override
    public boolean hasNext() {
        return currentIndex < employees.size();
    }

    // Purpose: Returns the next employee and advances pointer.
    // Syntax: Throws `NoSuchElementException` when iteration is finished.
    @Override
    public Employee next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return employees.get(currentIndex++);
    }
}
