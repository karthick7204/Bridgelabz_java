package main.java.JavaProgrammingElements.level1;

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
