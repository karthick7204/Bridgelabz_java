package main.java.JavaProgrammingElements.level1;
/*
 * Author: Karthick Raja
 * Date: December 17, 2026
 * Program: CentimetersToFeet
 *
 * Explanation:
 * This program reads a height in centimeters from the user using Scanner,
 * converts it to total inches by dividing by 2.54, extracts whole feet by
 * casting (totalInches / 12) to int, computes the remaining inches using
 * modulo 12, displays the converted height, and closes the Scanner stream.
 */
import java.util.Scanner;

public class CentimetersToFeet {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take height in centimeters from user
        System.out.print("Enter height in cm: ");
        double heightCm = input.nextDouble();

        // Convert cm to total inches, then split into feet and remaining inches
        double totalInches = heightCm / 2.54;
        int feet = (int) (totalInches / 12);
        double inches = totalInches % 12;

        // Display output
        System.out.println(
                "Your Height in cm is " + heightCm +
                        " while in feet is " + feet +
                        " and inches is " + inches
        );

        input.close();
    }
}
