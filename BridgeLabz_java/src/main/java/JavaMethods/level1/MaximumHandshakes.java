package java.JavaMethods.level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: MaximumHandshakes
 *
 * Explanation:
 * This program reads the number of students using Scanner, computes the
 * maximum possible handshakes using the combination formula n * (n - 1) / 2
 * inside a method, displays the result, and closes the Scanner stream.
 */
import java.util.Scanner;

public class MaximumHandshakes {
    public static long calculateHandshakes(int n) {
        return ((long) n * (n - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        if (numberOfStudents < 0) {
            System.out.println("Number of students cannot be negative.");
            input.close();
            return;
        }

        long handshakes = calculateHandshakes(numberOfStudents);
        System.out.println("Maximum number of possible handshakes: " + handshakes);

        input.close();
    }
}
