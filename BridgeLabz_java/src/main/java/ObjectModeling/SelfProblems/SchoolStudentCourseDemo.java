package main.java.ObjectModeling.SelfProblems;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: SchoolStudentCourseDemo
 *
 * Explanation:
 * Models aggregation between School and Student (students exist independently)
 * and many-to-many association between Student and Course.
 */

import java.util.ArrayList;
import java.util.List;

class Course {
    private final String courseCode; // Unique course identifier
    private final String title;      // Course name
    private final List<Student> enrolledStudents = new ArrayList<>(); // Associated students

    Course(String courseCode, String title) {
        this.courseCode = courseCode;
        this.title = title;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getTitle() {
        return title;
    }

    // Adds student once to avoid duplicate enrollment rows
    void registerStudent(Student student) {
        if (student != null && !enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }

    // Displays all students enrolled in this course
    public void displayEnrolledStudents() {
        System.out.println("Course [" + courseCode + "] " + title + " -> Enrolled Students:");
        if (enrolledStudents.isEmpty()) {
            System.out.println("  [No students enrolled]");
            return;
        }
        for (Object item : enrolledStudents) {
            if (item instanceof Student) { // Runtime guard before cast
                Student s = (Student) item;
                System.out.println("  - " + s.getName() + " (" + s.getStudentId() + ")");
            }
        }
    }
}

class Student {
    private final String studentId; // Unique student ID
    private final String name;      // Student name
    private final List<Course> courses = new ArrayList<>(); // Associated courses

    Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    // Bidirectional enrollment guarded by instanceof
    public void enrollCourse(Object obj) {
        if (!(obj instanceof Course)) {
            System.out.println("Skipped: not a valid Course.");
            return;
        }
        Course course = (Course) obj;
        if (!courses.contains(course)) {
            courses.add(course);
            course.registerStudent(this);
        }
    }

    // Displays every course this student is enrolled in
    public void viewCourses() {
        System.out.println("Student: " + name + " (" + studentId + ") -> Courses:");
        if (courses.isEmpty()) {
            System.out.println("  [No courses enrolled]");
            return;
        }
        for (Object item : courses) {
            if (item instanceof Course) {
                Course c = (Course) item;
                System.out.println("  - [" + c.getCourseCode() + "] " + c.getTitle());
            }
        }
    }
}

class School {
    private final String schoolName; // School label
    private final List<Student> students = new ArrayList<>(); // Aggregated student references

    School(String schoolName) {
        this.schoolName = schoolName;
    }

    // Aggregates an existing Student into the school roster
    public void admitStudent(Object obj) {
        if (!(obj instanceof Student)) {
            System.out.println("Skipped: not a valid Student.");
            return;
        }
        Student student = (Student) obj;
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    public void displayRoster() {
        System.out.println("School: " + schoolName + " (" + students.size() + " students)");
        for (Student s : students) {
            System.out.println("  - " + s.getName() + " (" + s.getStudentId() + ")");
        }
    }
}

public class SchoolStudentCourseDemo {
    public static void main(String[] args) {
        // Create standalone students and courses
        Student karthick = new Student("STU-1", "Karthick Raja");
        Student kishore = new Student("STU-2", "Kishore");

        Course dsa = new Course("CS201", "Data Structures");
        Course os = new Course("CS202", "Operating Systems");

        // Enroll students across multiple courses
        karthick.enrollCourse(dsa);
        karthick.enrollCourse(os);
        kishore.enrollCourse(dsa);

        // Aggregate students into School
        School school = new School("SRM School of Computing");
        school.admitStudent(karthick);
        school.admitStudent(kishore);

        school.displayRoster();
        karthick.viewCourses();
        dsa.displayEnrolledStudents();
    }
}
