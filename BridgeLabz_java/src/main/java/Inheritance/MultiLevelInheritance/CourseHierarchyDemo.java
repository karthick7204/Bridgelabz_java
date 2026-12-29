package main.java.Inheritance.MultilevelInheritance;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: CourseHierarchyDemo
 *
 * Explanation:
 * Demonstrates multilevel inheritance across Course -> OnlineCourse ->
 * PaidOnlineCourse, accumulating platform, recording, and pricing fields.
 */

class Course {
    // Level 1 base attributes for all courses
    protected final String courseName;
    protected final int durationHours;

    // Initializes base course fields
    Course(String courseName, int durationHours) {
        this.courseName = courseName;
        this.durationHours = durationHours;
    }

    // Displays generic course details
    public void displayDetails() {
        System.out.println("Course: " + courseName + " | Duration: " + durationHours + "h");
    }
}

class OnlineCourse extends Course {
    // Level 2 online-delivery attributes
    protected final String platform;
    protected final boolean isRecorded;

    // Chains to Course constructor and sets platform details
    OnlineCourse(String courseName, int durationHours, String platform, boolean isRecorded) {
        super(courseName, durationHours);
        this.platform = platform;
        this.isRecorded = isRecorded;
    }

    // Displays online course details
    @Override
    public void displayDetails() {
        System.out.println("OnlineCourse -> " + courseName + " | Platform: " + platform
                + " | Recorded: " + isRecorded);
    }
}

class PaidOnlineCourse extends OnlineCourse {
    // Level 3 pricing attributes
    private final double fee;
    private final double discount;

    // Chains to OnlineCourse constructor and sets fee/discount
    PaidOnlineCourse(String courseName, int durationHours, String platform, boolean isRecorded,
                     double fee, double discount) {
        super(courseName, durationHours, platform, isRecorded);
        this.fee = fee;
        this.discount = discount;
    }

    // Computes net price after applying percentage discount
    public double finalPrice() {
        return fee - (fee * discount / 100.0);
    }

    // Displays full paid online course summary including final fee
    @Override
    public void displayDetails() {
        System.out.println("PaidOnlineCourse -> " + courseName + " | Platform: " + platform
                + " | Final Fee: " + finalPrice() + " (Discount: " + discount + "%)");
    }
}

public class CourseHierarchyDemo {
    public static void main(String[] args) {
        // Store PaidOnlineCourse behind a base Course reference
        Course course = new PaidOnlineCourse("Java 21 & System Design", 40, "Coursera", true, 5000.0, 20.0);

        // Verify runtime type before displaying details
        if (course instanceof PaidOnlineCourse) {
            course.displayDetails();
        }
    }
}
