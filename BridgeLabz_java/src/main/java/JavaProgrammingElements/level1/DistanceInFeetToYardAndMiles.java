package main.java.JavaProgrammingElements.level1;
/*
 * Author: Karthick Raja
 * Date: December 17, 2026
 * Program: DistanceInFeetToYardAndMiles
 *
 * Explanation:
 * This program reads a distance in feet from the user using Scanner,
 * converts it to yards by dividing by 3.0, converts the yards into miles by
 * dividing by 1760.0, displays all three measurements, and closes the Scanner
 * stream.
 */
import java.util.Scanner;

public class DistanceInFeetToYardAndMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read distance in feet from user
        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        // Convert feet to yards and miles
        double yards = distanceInFeet / 3.0;
        double miles = yards / 1760.0;

        // Display result
        System.out.println(
                "The distance in yards is " + yards +
                        " and in miles is " + miles +
                        " for " + distanceInFeet + " feet"
        );

        input.close();
    }
}
