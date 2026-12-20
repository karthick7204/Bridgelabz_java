package java.Arrays.level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: VotingEligibility
 *
 * Explanation:
 * This program reads the ages of 10 students into an integer array using
 * Scanner, checks each student's eligibility to vote (including invalid
 * negative ages), prints the result, and closes the Scanner stream.
 */
import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Define an array for 10 student ages
        int[] ages = new int[10];

        // Read ages from the user
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        // Check voting eligibility for each student
        for(int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                System.out.println("Invalid age: " + ages[i]);
            } else if (ages[i] >= 18) {
                System.out.println("The student with the age " + ages[i] + " can vote.");
            } else {
                System.out.println("The student with the age " + ages[i] + " cannot vote.");
            }
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
