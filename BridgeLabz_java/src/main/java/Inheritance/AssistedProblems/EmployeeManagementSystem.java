package main.java.Inheritance.AssistedProblems;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: EmployeeManagementSystem
 *
 * Explanation:
 * Demonstrates inheritance and method overriding across Employee, Manager,
 * Developer, and Intern, with an instanceof guard before printing details.
 */

class Employee {
    // Shared protected fields accessible to subclasses within this hierarchy
    protected final String name;
    protected final int id;
    protected final double salary;

    // Base constructor initializing common employee attributes
    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    // Default display method overridden by each specific employee role
    public void displayDetails() {
        System.out.println("Employee -> ID: " + id + " | Name: " + name + " | Salary: " + salary);
    }
}

class Manager extends Employee {
    // Subclass-specific attribute for managers
    private final int teamSize;

    // Chains to Employee constructor with super() and sets teamSize
    Manager(String name, int id, double salary, int teamSize) {
        super(name, id, salary);
        this.teamSize = teamSize;
    }

    // Overrides base display to include manager team size
    @Override
    public void displayDetails() {
        System.out.println("Manager -> ID: " + id + " | Name: " + name
                + " | Salary: " + salary + " | Team Size: " + teamSize);
    }
}

class Developer extends Employee {
    // Subclass-specific attribute for developers
    private final String programmingLanguage;

    // Chains to Employee constructor with super() and sets programmingLanguage
    Developer(String name, int id, double salary, String programmingLanguage) {
        super(name, id, salary);
        this.programmingLanguage = programmingLanguage;
    }

    // Overrides base display to include developer tech stack
    @Override
    public void displayDetails() {
        System.out.println("Developer -> ID: " + id + " | Name: " + name
                + " | Salary: " + salary + " | Stack: " + programmingLanguage);
    }
}

class Intern extends Employee {
    // Subclass-specific attribute for interns
    private final int durationMonths;

    // Chains to Employee constructor with super() and sets internship duration
    Intern(String name, int id, double salary, int durationMonths) {
        super(name, id, salary);
        this.durationMonths = durationMonths;
    }

    // Overrides base display to include stipend and duration
    @Override
    public void displayDetails() {
        System.out.println("Intern -> ID: " + id + " | Name: " + name
                + " | Stipend: " + salary + " | Duration: " + durationMonths + " months");
    }
}

public class EmployeeManagementSystem {
    // Guard clause ensuring safe runtime type check before casting and calling displayDetails()
    public static void printIfEmployee(Object obj) {
        if (!(obj instanceof Employee)) {
            System.out.println("Skipped: object is not an Employee.");
            return;
        }
        ((Employee) obj).displayDetails();
    }

    public static void main(String[] args) {
        // Polymorphic array holding different Employee subclasses
        Employee[] staff = {
                new Manager("Karthick Raja", 101, 120000.0, 8),
                new Developer("Kishore", 102, 85000.0, "Java / TypeScript"),
                new Intern("Amsavigneshwari", 103, 20000.0, 6)
        };

        // Iterate through staff and dispatch each subclass's overridden method
        for (Employee member : staff) {
            printIfEmployee(member);
        }

        // Verify guard clause with a non-Employee object
        printIfEmployee("Not an Employee");
    }
}
