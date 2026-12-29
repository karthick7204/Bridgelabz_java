package main.java.ObjectModeling.SelfProblems;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: UniversityCompositionAggregationDemo
 *
 * Explanation:
 * Combines composition for University -> Department (deleting University
 * clears all Departments) with aggregation for Faculty (faculty members can
 * exist outside any department).
 */

import java.util.ArrayList;
import java.util.List;

class Faculty {
    private final String facultyId;      // Faculty ID
    private final String name;           // Faculty name
    private final String specialization; // Research/teaching focus

    Faculty(String facultyId, String name, String specialization) {
        this.facultyId = facultyId;
        this.name = name;
        this.specialization = specialization;
    }

    public String getName() {
        return name;
    }

    public void displayFaculty() {
        System.out.println("      * " + name + " [" + facultyId + "] - " + specialization);
    }
}

class Department {
    private final String deptName; // Department name
    private final List<Faculty> facultyMembers = new ArrayList<>(); // Aggregation list

    Department(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
    }

    // Assigns an independent Faculty instance to this department
    public void assignFaculty(Object obj) {
        if (!(obj instanceof Faculty)) {
            System.out.println("Skipped: not a valid Faculty.");
            return;
        }
        Faculty faculty = (Faculty) obj;
        if (!facultyMembers.contains(faculty)) {
            facultyMembers.add(faculty);
        }
    }

    public void displayDepartment() {
        System.out.println("  Department: " + deptName + " (" + facultyMembers.size() + " faculty)");
        for (Faculty f : facultyMembers) {
            f.displayFaculty();
        }
    }

    // Clears links without deleting the Faculty objects themselves
    void clearAssignments() {
        facultyMembers.clear();
    }
}

class University {
    private final String name; // University name
    private final List<Department> departments = new ArrayList<>(); // Composition list

    University(String name) {
        this.name = name;
    }

    // Creates and owns a Department inside this University
    public Department addDepartment(String deptName) {
        Department dept = new Department(deptName);
        departments.add(dept);
        return dept;
    }

    public void displayUniversity() {
        System.out.println("University: " + name + " (" + departments.size() + " departments)");
        for (Department dept : departments) {
            dept.displayDepartment();
        }
    }

    // Deletes all composed departments and clears their faculty lists
    public void deleteUniversity() {
        for (Department dept : departments) {
            dept.clearAssignments();
        }
        departments.clear();
        System.out.println("University \"" + name + "\" deleted; all departments removed.");
    }
}

public class UniversityCompositionAggregationDemo {
    public static void main(String[] args) {
        // Independent faculty objects (survive department/university deletion)
        Faculty profMeera = new Faculty("FAC-1", "Dr. Meera", "Distributed Systems");
        Faculty profArjun = new Faculty("FAC-2", "Dr. Arjun", "Computer Vision");

        // Composed departments owned by University
        University univ = new University("SRMIST");
        Department cse = univ.addDepartment("CSE");
        Department it = univ.addDepartment("IT");

        cse.assignFaculty(profMeera);
        it.assignFaculty(profMeera); // Shared across departments
        it.assignFaculty(profArjun);

        univ.displayUniversity();

        // Tear down university and departments
        univ.deleteUniversity();
        univ.displayUniversity();
        System.out.println("Surviving independent faculty: " + profMeera.getName() + ", " + profArjun.getName());
    }
}
