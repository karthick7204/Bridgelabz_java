package main.java.JavaControlFlow.Level1;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: PersonCanVote
 *
 * Explanation:
 * This program reads a person's age using Scanner, checks whether they meet
 * the minimum voting age of 18, prints whether they can vote along with their
 * age, and closes the Scanner stream.
 */
import java.util.Scanner;

public class PersonCanVote {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the person's age
        System.out.print("age: ");
        int age = input.nextInt();

        // Check eligibility against the legal voting age threshold (18)
        if (age >= 18) {
            // Eligible to vote
            System.out.print("the person age is " + age + " and can vote");
        } else {
            // Below the voting age threshold
            System.out.print("the person age is " + age + " and cannot vote");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
