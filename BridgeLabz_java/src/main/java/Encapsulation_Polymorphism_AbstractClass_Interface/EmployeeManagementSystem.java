package main.java.EncapsulationPolymorphismAbstractInterfaces;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: EmployeeManagementSystem
 *
 * Explanation:
 * Combines an abstract Employee base class, Department interface, private
 * fields with validated accessors, and polymorphic payroll processing.
 */

import java.util.ArrayList;
import java.util.List;

// Interface contract for assigning and inspecting department metadata
interface Department {
    void assignDepartment(String departmentName); // Assigns a department to the employee
    String getDepartmentDetails();               // Returns the assigned department details
}

abstract class Employee implements Department {
    // Private encapsulated fields to block direct external mutation
    private final int employeeId;                   // Immutable employee identifier
    private String name;                             // Employee full name
    private double baseSalary;                       // Base salary before bonuses/hours
    private String departmentName = "Unassigned";    // Default department until assigned

    // Constructor validates name and baseSalary through setters
    Employee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        setName(name);
        setBaseSalary(baseSalary);
    }

    // Getter for immutable employeeId
    public int getEmployeeId() {
        return employeeId;
    }

    // Getter for employee name
    public String getName() {
        return name;
    }

    // Setter with blank check and trimming for data integrity
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        this.name = name.trim();
    }

    // Getter for baseSalary
    public double getBaseSalary() {
        return baseSalary;
    }

    // Setter rejecting negative base salaries
    public void setBaseSalary(double baseSalary) {
        if (baseSalary < 0) {
            throw new IllegalArgumentException("Base salary cannot be negative.");
        }
        this.baseSalary = baseSalary;
    }

    // Implements Department.assignDepartment() with validation
    @Override
    public void assignDepartment(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            throw new IllegalArgumentException("Department cannot be blank.");
        }
        this.departmentName = departmentName.trim();
    }

    // Implements Department.getDepartmentDetails()
    @Override
    public String getDepartmentDetails() {
        return departmentName;
    }

    // Abstract payroll hook implemented differently by each subclass
    public abstract double calculateSalary();

    // Concrete summary method calling the polymorphic calculateSalary()
    public void displayDetails() {
        System.out.println("ID: " + employeeId
                + " | Name: " + name
                + " | Dept: " + departmentName
                + " | Salary: " + calculateSalary());
    }
}

class FullTimeEmployee extends Employee {
    private double bonus; // Fixed bonus added to base salary

    // Chains to Employee constructor and clamps bonus to non-negative
    FullTimeEmployee(int employeeId, String name, double baseSalary, double bonus) {
        super(employeeId, name, baseSalary);
        this.bonus = Math.max(0, bonus);
    }

    // Full-time salary = base salary + bonus
    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;   // Number of part-time hours logged
    private double hourlyRate; // Rate paid per worked hour

    // Chains to Employee constructor and initializes hourly pay fields
    PartTimeEmployee(int employeeId, String name, double baseSalary, int hoursWorked, double hourlyRate) {
        super(employeeId, name, baseSalary);
        this.hoursWorked = Math.max(0, hoursWorked);
        this.hourlyRate = Math.max(0, hourlyRate);
    }

    // Part-time salary = base salary + (hours * rate)
    @Override
    public double calculateSalary() {
        return getBaseSalary() + (hoursWorked * hourlyRate);
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        // Polymorphic list holding both full-time and part-time employees
        List<Employee> employees = new ArrayList<>();

        Employee e1 = new FullTimeEmployee(101, "Karthick Raja", 60000.0, 10000.0);
        e1.assignDepartment("Backend Engineering"); // Assigns department via interface method

        Employee e2 = new PartTimeEmployee(102, "Kishore", 10000.0, 40, 500.0);
        e2.assignDepartment("ML Research");

        employees.add(e1);
        employees.add(e2);

        // Dynamic dispatch over Employee references
        for (Employee emp : employees) {
            emp.displayDetails();
        }
    }
}
