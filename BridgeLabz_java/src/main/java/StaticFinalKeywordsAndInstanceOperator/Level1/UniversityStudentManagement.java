package main.java.StaticFinalKeywordsAndInstanceOperator.Level1;
/*
 * Author: Karthick Raja
 * Date: December 26, 2026
 * Program: UniversityStudentManagement
 *
 * Explanation:
 * Defines a Student class demonstrating static members (universityName,
 * totalStudents, displayTotalStudents), a final rollNumber field, 'this' for
 * constructor initialization, and 'instanceof' guards before displaying
 * details or updating a student's grade.
 */

class Student {
    // Shared university name across all Student instances
    static String universityName = "SRM Institute of Science and Technology";

    // Running count of enrolled students
    private static int totalStudents = 0;

    // Immutable roll number assigned once per student
    final int rollNumber;

    // Instance fields unique to each student
    String name;
    String grade;

    // Parameterized constructor using 'this' to initialize fields and increment enrollment count
    public Student(String name, int rollNumber, String grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        totalStudents++;
    }

    // Static method displaying the total number of enrolled students
    public static void displayTotalStudents() {
        System.out.println("Total Students Enrolled: " + totalStudents);
    }

    // Updates the student's grade after basic non-blank validation
    public void updateGrade(String newGrade) {
        if (newGrade == null || newGrade.isBlank()) {
            System.out.println("Invalid grade for roll number " + rollNumber + ".");
            return;
        }
        this.grade = newGrade.trim();
        System.out.println("Updated grade for " + name + " (Roll #" + rollNumber + ") to " + this.grade);
    }

    // Displays this student's details alongside the shared university name
    public void displayStudentDetails() {
        System.out.println("University: " + universityName
                + " | Roll Number: " + rollNumber
                + " | Name: " + name
                + " | Grade: " + grade);
    }
}

public class UniversityStudentManagement {
    // Checks runtime type with instanceof before displaying student details
    public static void displayIfStudent(Object obj) {
        if (obj instanceof Student) {
            Student student = (Student) obj;
            student.displayStudentDetails();
        } else {
            System.out.println("Provided object is not an instance of Student.");
        }
    }

    // Checks runtime type with instanceof before updating a student's grade
    public static void updateGradeIfStudent(Object obj, String newGrade) {
        if (obj instanceof Student) {
            Student student = (Student) obj;
            student.updateGrade(newGrade);
        } else {
            System.out.println("Cannot update grade: object is not an instance of Student.");
        }
    }

    public static void main(String[] args) {
        // Enroll two students
        Student s1 = new Student("Karthick Raja", 101, "A");
        Student s2 = new Student("Kishore", 102, "B+");

        // Display details using instanceof guards
        displayIfStudent(s1);
        displayIfStudent(s2);
        displayIfStudent("Not a student");

        // Update grades using instanceof guards and re-display
        updateGradeIfStudent(s1, "A+");
        updateGradeIfStudent("Invalid target", "A");
        displayIfStudent(s1);

        // Display total enrolled students via static method
        Student.displayTotalStudents();
    }
}
