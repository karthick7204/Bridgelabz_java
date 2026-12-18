package main.java.JavaProgrammingElements.level1;
/*
 * Author: Karthick Raja
 * Date: December 17, 2026
 * Program: MaximumNumberOfHandshakes
 *
 * Explanation:
 * This program reads the number of students from the user using Scanner,
 * calculates the maximum number of unique handshakes using the combination
 * formula n * (n - 1) / 2, displays the result, and closes the Scanner
 * stream.
 */
import java.util.Scanner;

public class MaximumNumberOfHandshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get integer input for numberOfStudents
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        // Calculate maximum handshakes: n * (n - 1) / 2
        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        // Display result
        System.out.println(
                "The maximum number of possible handshakes among " +
                        numberOfStudents + " students is " + handshakes
        );

        input.close();
    }
}
