package main.java.Inheritance.HierarchicalInheritance;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: SchoolRolesHierarchy
 *
 * Explanation:
 * Demonstrates hierarchical inheritance where Teacher, Student, and Staff
 * extend Person and implement role-specific displayRole() output.
 */

class Person {
    // Common identity attributes shared across school roles
    protected final String name;
    protected final int age;

    // Base constructor setting name and age
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Generic role output overridden by each subclass
    public void displayRole() {
        System.out.println("Person -> " + name + " (Age: " + age + ")");
    }
}

class Teacher extends Person {
    // Subject taught by this teacher
    private final String subject;

    // Chains to Person constructor and sets subject
    Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    // Prints teacher role details
    @Override
    public void displayRole() {
        System.out.println("Teacher -> " + name + " | Subject: " + subject);
    }
}

class Student extends Person {
    // Academic grade for this student
    private final String grade;

    // Chains to Person constructor and sets grade
    Student(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;
    }

    // Prints student role details
    @Override
    public void displayRole() {
        System.out.println("Student -> " + name + " | Grade: " + grade);
    }
}

class Staff extends Person {
    // Department assigned to this staff member
    private final String department;

    // Chains to Person constructor and sets department
    Staff(String name, int age, String department) {
        super(name, age);
        this.department = department;
    }

    // Prints staff role details
    @Override
    public void displayRole() {
        System.out.println("Staff -> " + name + " | Department: " + department);
    }
}

public class SchoolRolesHierarchy {
    public static void main(String[] args) {
        // Polymorphic array containing all three school roles
        Person[] members = {
                new Teacher("Dr. Meera", 42, "Algorithms"),
                new Student("Karthick Raja", 21, "A"),
                new Staff("Ramesh", 36, "Lab Operations")
        };

        // Guard with instanceof before calling each overridden displayRole()
        for (Object person : members) {
            if (person instanceof Person) {
                ((Person) person).displayRole();
            }
        }
    }
}
