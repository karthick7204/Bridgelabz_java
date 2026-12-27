package main.java.StaticFinalKeywordsAndInstanceOperator.Level1;
/*
 * Author: Karthick Raja
 * Date: December 26, 2026
 * Program: EmployeeManagementSystem
 *
 * Explanation:
 * Defines an Employee class demonstrating shared static members (companyName,
 * totalEmployees, displayTotalEmployee), instance attributes with 'this'
 * disambiguation, and an instanceof guard in EmployeeManagementSystem before
 * printing employee details.
 */

class Employee {
    // Shared company name across all Employee instances
    static String companyName = "Bridge labz";

    // Running count of Employee objects created
    static int totalEmployees;

    // Instance fields unique to each employee
    String name;
    int id;
    String designation;

    // Parameterized constructor using 'this' to resolve shadowing and increment count
    Employee(String name, int id, String designation) {
        this.name = name;
        this.id = id;
        this.designation = designation;
        totalEmployees++;
    }

    // Displays this employee's details alongside the shared company name
    void displayEmployeeDetails() {
        System.out.println("company name: " + companyName
                + " | name: " + name
                + " | id: " + id
                + " | designation: " + designation);
    }

    // Static method printing the total number of employees created
    static void displayTotalEmployee() {
        System.out.println("total employee: " + totalEmployees);
    }
}

public class EmployeeManagementSystem {
    // Verifies runtime type via instanceof before casting and displaying details
    public static void printIfObject(Object obj) {
        if (obj instanceof Employee) {
            Employee employee = (Employee) obj;
            employee.displayEmployeeDetails();
        } else {
            System.out.println("no employees");
        }
    }

    public static void main(String[] args) {
        // Create an Employee instance and print it after the instanceof check
        Employee employee1 = new Employee("karthick", 23, "software developer");
        printIfObject(employee1);

        // Display the shared total employee count
        Employee.displayTotalEmployee();
    }
}
