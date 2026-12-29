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

// Contract for assigning and inspecting department metadata
interface Department {
    void assignDepartment(String departmentName);
    String getDepartmentDetails();
}

abstract class Employee implements Department {
    // Encapsulated fields to prevent direct external mutation
    private final int employeeId;
    private String name;
    private double baseSalary;
    private String departmentName = "Unassigned";

    Employee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        setName(name);
        setBaseSalary(baseSalary);
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        this.name = name.trim();
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        if (baseSalary < 0) {
            throw new IllegalArgumentException("Base salary cannot be negative.");
        }
        this.baseSalary = baseSalary;
    }

    @Override
    public void assignDepartment(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            throw new IllegalArgumentException("Department cannot be blank.");
        }
        this.departmentName = departmentName.trim();
    }

    @Override
    public String getDepartmentDetails() {
        return departmentName;
    }

    // Subclasses compute compensation using their own pay model
    public abstract double calculateSalary();

    // Shared summary method using the polymorphic calculateSalary() hook
    public void displayDetails() {
        System.out.println("ID: " + employeeId
                + " | Name: " + name
                + " | Dept: " + departmentName
                + " | Salary: " + calculateSalary());
    }
}

class FullTimeEmployee extends Employee {
    private double bonus;

    FullTimeEmployee(int employeeId, String name, double baseSalary, double bonus) {
        super(employeeId, name, baseSalary);
        this.bonus = Math.max(0, bonus);
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    PartTimeEmployee(int employeeId, String name, double baseSalary, int hoursWorked, double hourlyRate) {
        super(employeeId, name, baseSalary);
        this.hoursWorked = Math.max(0, hoursWorked);
        this.hourlyRate = Math.max(0, hourlyRate);
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + (hoursWorked * hourlyRate);
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        Employee e1 = new FullTimeEmployee(101, "Karthick Raja", 60000.0, 10000.0);
        e1.assignDepartment("Backend Engineering");

        Employee e2 = new PartTimeEmployee(102, "Kishore", 10000.0, 40, 500.0);
        e2.assignDepartment("ML Research");

        employees.add(e1);
        employees.add(e2);

        // Polymorphic loop over Employee references
        for (Employee emp : employees) {
            emp.displayDetails();
        }
    }
}
