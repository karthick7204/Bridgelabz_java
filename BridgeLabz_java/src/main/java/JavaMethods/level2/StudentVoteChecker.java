package main.java.JavaMethods.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: StudentVoteChecker
 *
 * Explanation:
 * This program validates voting eligibility for 10 students using
 * canStudentVote(int age), prints each student's result, and closes the
 * Scanner stream.
 */
import java.util.Scanner;

public class StudentVoteChecker {
    // Method to check whether a student is eligible to vote
    public boolean canStudentVote(int age) {
        // Negative ages are invalid and cannot vote
        if (age < 0) {
            return false;
        }
        // Eligible if age is 18 or above
        return age >= 18;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentVoteChecker checker = new StudentVoteChecker();

        // Array to store ages of 10 students
        int[] ages = new int[10];

        // Read ages from the user
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        // Check and print voting eligibility for each student
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                System.out.println("Student " + (i + 1) + " has an invalid age (" + ages[i] + ") and cannot vote.");
            } else if (checker.canStudentVote(ages[i])) {
                System.out.println("Student " + (i + 1) + " (age " + ages[i] + ") can vote.");
            } else {
                System.out.println("Student " + (i + 1) + " (age " + ages[i] + ") cannot vote.");
            }
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
