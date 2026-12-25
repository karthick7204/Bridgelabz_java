package main.java.JavaConstructorsAndAccessModifiers.AccessModifiers;
/*
 * Author: Karthick Raja
 * Date: December 25, 2026
 * Program: EmployeeRecords
 *
 * Explanation:
 * Defines an Employee class demonstrating public (employeeID), protected
 * (department), and private (salary) access modifiers with public methods to
 * read and modify salary, plus a Manager subclass demonstrating direct access
 * to employeeID and department.
 */

class Employee {
    // Public member accessible from anywhere
    public int employeeID;

    // Protected member accessible within this package and subclasses
    protected String department;

    // Private member accessible only within the Employee class
    private double salary;

    // Parameterized constructor initializing all employee attributes
    public Employee(int employeeID, String department, double salary) {
        this.employeeID = employeeID;
        this.department = department;
        setSalary(salary);
    }

    // Public getter to read the private salary field
    public double getSalary() {
        return salary;
    }

    // Public setter to modify the private salary field with non-negative validation
    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
        this.salary = salary;
    }

    // Displays employee details
    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeID
                + " | Department: " + department
                + " | Salary: " + salary);
    }
}

class Manager extends Employee {
    int teamSize;

    // Chains to superclass Employee constructor and sets team size
    public Manager(int employeeID, String department, double salary, int teamSize) {
        super(employeeID, department, salary);
        this.teamSize = teamSize;
    }

    // Demonstrates direct access to public 'employeeID' and protected 'department'
    // Private 'salary' must be read via the public getSalary() method
    public void displayManagerDetails() {
        System.out.println("Manager -> ID (public): " + employeeID
                + " | Department (protected): " + department
                + " | Salary (via getter): " + getSalary()
                + " | Team Size: " + teamSize);
    }
}

public class EmployeeRecords {
    public static void main(String[] args) {
        // Test Employee class and private salary modification via public method
        Employee emp1 = new Employee(301, "Backend Engineering", 65000.0);
        emp1.displayEmployeeDetails();

        emp1.setSalary(72000.0);
        System.out.println("Updated Salary (via getter): " + emp1.getSalary());

        // Test Manager subclass accessing public employeeID and protected department directly
        Manager mgr1 = new Manager(401, "Platform Engineering", 110000.0, 8);
        mgr1.displayManagerDetails();
    }
}
