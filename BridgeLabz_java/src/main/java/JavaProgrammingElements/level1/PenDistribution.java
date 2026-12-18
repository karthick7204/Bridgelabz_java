package main.java.JavaProgrammingElements.level1;
/*
 * Author: Karthick Raja
 * Date: December 17, 2026
 * Program: PenDistribution
 *
 * Explanation:
 * This program initializes 14 pens and 3 students, calculates how many pens
 * each student receives using integer division (totalPens / students), finds
 * the undistributed remainder using modulo (totalPens % students), and prints
 * both results to the console.
 */
public class PenDistribution {
    public static void main(String[] args) {
        // Define total pens and number of students
        int totalPens = 14;
        int students = 3;

        // Calculate pens per student and remaining pens
        int pensPerStudent = totalPens / students;
        int remainingPens = totalPens % students;

        // Display the result
        System.out.println(
                "The Pen Per Student is " + pensPerStudent +
                        " and the remaining pen not distributed is " + remainingPens
        );
    }
}
