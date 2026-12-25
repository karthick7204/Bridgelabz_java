package main.java.JavaConstructorsAndAccessModifiers.AccessModifiers;
/*
 * Author: Karthick Raja
 * Date: December 25, 2026
 * Program: UniversityManagementSystem
 *
 * Explanation:
 * Demonstrates public, protected, and private access modifiers through
 * Student and its subclass PostGraduateStudent, including public CGPA
 * accessor/mutator methods and direct protected name access.
 */

class Student {
    // Public member accessible from any package
    public int rollNumber;

    // Protected member accessible within this package and subclasses
    protected String name;

    // Private member encapsulated within Student
    private double cgpa;

    // Parameterized constructor delegating CGPA validation to setCGPA
    Student(int rollNumber, String name, double cgpa) {
        this.rollNumber = rollNumber;
        this.name = name;
        setCGPA(cgpa);
    }

    // Public setter with basic range validation for CGPA
    public void setCGPA(double cgpa) {
        if (cgpa < 0.0 || cgpa > 10.0) {
            throw new IllegalArgumentException("CGPA must be between 0.0 and 10.0.");
        }
        this.cgpa = cgpa;
    }

    // Public getter to read encapsulated CGPA
    public double getCGPA() {
        return cgpa;
    }

    // Prints undergraduate student details
    public void displayStudentDetails() {
        System.out.println("Roll Number: " + rollNumber
                + " | Name: " + name
                + " | CGPA: " + cgpa);
    }
}

class PostGraduateStudent extends Student {
    String specialization;

    // Chains to Student constructor and sets PG specialization
    public PostGraduateStudent(int rollNumber, String name, double cgpa, String specialization) {
        super(rollNumber, name, cgpa);
        this.specialization = specialization;
    }

    // Demonstrates direct access to protected 'name' and inherited public 'rollNumber'
    public void displayPostgraduateDetails() {
        System.out.println("PG Student -> Roll Number: " + rollNumber
                + " | Name (protected): " + name
                + " | CGPA: " + getCGPA()
                + " | Specialization: " + specialization);
    }
}

public class UniversityManagementSystem {
    public static void main(String[] args) {
        // Verify initial Student state and public CGPA mutation
        Student student1 = new Student(23, "karthick", 8.1);
        student1.displayStudentDetails();

        student1.setCGPA(9.0);
        System.out.println("Updated CGPA: " + student1.getCGPA());

        // Verify subclass access to protected fields
        PostGraduateStudent student2 = new PostGraduateStudent(24, "karthick", 8.6, "information technology");
        student2.displayPostgraduateDetails();
    }
}
