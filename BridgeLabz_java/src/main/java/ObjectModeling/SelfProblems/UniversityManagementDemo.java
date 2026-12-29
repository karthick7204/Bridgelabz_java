package main.java.ObjectModeling.SelfProblems;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: UniversityManagementDemo
 *
 * Explanation:
 * Demonstrates association and aggregation among Student, Professor, and
 * Course using enrollCourse() and assignProfessor().
 */

import java.util.ArrayList;
import java.util.List;

class Professor {
    private final String professorId; // Professor ID
    private final String name;        // Professor name
    private final List<Course> assignedCourses = new ArrayList<>(); // Taught courses

    Professor(String professorId, String name) {
        this.professorId = professorId;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    void addCourse(Course course) {
        if (course != null && !assignedCourses.contains(course)) {
            assignedCourses.add(course);
        }
    }

    public void displayCourses() {
        System.out.println("Professor " + name + " teaches:");
        for (Course c : assignedCourses) {
            System.out.println("  - [" + c.getCode() + "] " + c.getTitle());
        }
    }
}

class Course {
    private final String code;      // Course code
    private final String title;     // Course title
    private Professor instructor;   // Aggregated professor reference
    private final List<Student> students = new ArrayList<>(); // Enrolled students

    Course(String code, String title) {
        this.code = code;
        this.title = title;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    // Links Course and Professor bidirectionally with instanceof guard
    public void assignProfessor(Object profObj) {
        if (!(profObj instanceof Professor)) {
            System.out.println("Skipped: not a valid Professor.");
            return;
        }
        Professor prof = (Professor) profObj;
        this.instructor = prof;
        prof.addCourse(this);
        System.out.println("Assigned Prof. " + prof.getName() + " to [" + code + "] " + title);
    }

    void addStudent(Student student) {
        if (student != null && !students.contains(student)) {
            students.add(student);
        }
    }

    public void displaySummary() {
        String profName = (instructor != null) ? instructor.getName() : "Unassigned";
        System.out.println("Course [" + code + "] " + title
                + " | Instructor: " + profName
                + " | Enrolled: " + students.size());
    }
}

class Student {
    private final String studentId; // Student ID
    private final String name;      // Student name
    private final List<Course> enrolledCourses = new ArrayList<>(); // Enrolled courses

    Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Links Student and Course with instanceof guard
    public void enrollCourse(Object courseObj) {
        if (!(courseObj instanceof Course)) {
            System.out.println("Skipped: not a valid Course.");
            return;
        }
        Course course = (Course) courseObj;
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            course.addStudent(this);
            System.out.println(name + " enrolled in [" + course.getCode() + "] " + course.getTitle());
        }
    }
}

public class UniversityManagementDemo {
    public static void main(String[] args) {
        Professor profSuresh = new Professor("P-1", "Dr. Suresh");
        Course algorithms = new Course("CS301", "Design & Analysis of Algorithms");
        Course ai = new Course("CS305", "AI Agents");

        algorithms.assignProfessor(profSuresh);
        ai.assignProfessor(profSuresh);

        Student karthick = new Student("S-1", "Karthick Raja");
        Student kishore = new Student("S-2", "Kishore");

        karthick.enrollCourse(algorithms);
        karthick.enrollCourse(ai);
        kishore.enrollCourse(algorithms);

        algorithms.displaySummary();
        ai.displaySummary();
        profSuresh.displayCourses();
    }
}
