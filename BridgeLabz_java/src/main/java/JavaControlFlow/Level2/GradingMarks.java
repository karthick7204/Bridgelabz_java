package main.java.JavaControlFlow.Level2;
/*
 * Author: Karthick Raja
 * Date: December 19, 2026
 * Program: GradingMarks
 *
 * Explanation:
 * This program reads Physics, Chemistry, and Mathematics marks from the user
 * using Scanner, calculates the average percentage, assigns a grade and
 * agency-normalized level using an if-else-if ladder, prints the result, and
 * closes the Scanner stream.
 */
import java.util.Scanner;

public class GradingMarks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read marks for each subject
        System.out.println("enter your physics mark: ");
        int physicsMark = input.nextInt();

        System.out.println("enter your chemistry mark: ");
        int chemistryMark = input.nextInt();

        System.out.println("enter your maths mark: ");
        int mathsMark = input.nextInt();

        // Compute average percentage across the three subjects using floating-point division
        double percentage = (double) (physicsMark + chemistryMark + mathsMark) / 3.0;

        // Map percentage thresholds to letter grades and performance levels
        if (percentage >= 80) {
            System.out.println("Grade = 'A'");
            System.out.println("Level 4 above agency-normalized standards");
        } else if (percentage >= 70) {
            System.out.println("Grade = 'B'");
            System.out.println("Level 3 at agency-normalized standards");
        } else if (percentage >= 60) {
            System.out.println("Grade = 'C'");
            System.out.println("Level 2 below but approaching agency-normalized standards");
        } else if (percentage >= 50) {
            System.out.println("Grade = 'D'");
            System.out.println("Level 1 well below agency-normalized standards");
        } else if (percentage >= 40) {
            System.out.println("Grade = 'E'");
            System.out.println("Level 1 too below agency-normalized standards");
        } else {
            System.out.println("Grade = 'R'");
            System.out.println("Remedial Standards");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
