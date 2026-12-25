package main.java.JavaConstructorsAndAccessModifiers.InstanceVsClassVariableAndMethods;
/*
 * Author: Karthick Raja
 * Date: December 25, 2026
 * Program: OnlineCourseManagement
 *
 * Explanation:
 * Defines a Course class with instance fields (courseName, duration, fee) and
 * a shared static instituteName field, along with displayCourseDetails() and
 * updateInstituteName(), then demonstrates both in main().
 */

class Course {
    // Instance variables unique to each Course object
    String courseName;
    int duration;
    int fee;

    // Class (static) variable shared across all Course instances
    static String instituteName = "BridgeLabz";

    // Parameterized constructor initializing course details
    public Course(String courseName, int duration, int fee) {
        this.courseName = courseName;
        this.duration = duration;
        this.fee = fee;
    }

    // Instance method displaying this course's details and current institute name
    public void displayCourseDetails() {
        System.out.println("Institute: " + instituteName
                + " | Course: " + courseName
                + " | Duration: " + duration + " weeks"
                + " | Fee: " + fee);
    }

    // Class (static) method updating the shared institute name for all courses
    public static void updateInstituteName(String newInstituteName) {
        instituteName = newInstituteName;
    }
}

public class OnlineCourseManagement {
    public static void main(String[] args) {
        // Instantiate a course and print initial details
        Course course1 = new Course("oops", 40, 1500);
        course1.displayCourseDetails();

        // Update static instituteName (prefer Course.updateInstituteName("winter") to avoid instance-access warnings)
        course1.updateInstituteName("winter");
        course1.displayCourseDetails();
    }
}
