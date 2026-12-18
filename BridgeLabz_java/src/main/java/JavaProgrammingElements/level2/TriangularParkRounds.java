package main.java.JavaProgrammingElements.level2;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: TriangularParkRounds
 *
 * Explanation:
 * This program reads the three sides of a triangular park (in meters) using
 * Scanner, calculates the perimeter, converts a 5 km target distance to 5000
 * meters, computes the number of rounds required, prints the result, and
 * closes the Scanner stream.
 */
import java.util.Scanner;

public class TriangularParkRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the three sides of the triangular park in meters
        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();

        // Perimeter = sum of all three sides (in meters)
        double perimeter = side1 + side2 + side3;

        // Convert target run distance from 5 km to 5000 meters to match side units
        double targetDistanceMeters = 5000.0;

        // Number of complete/fractional rounds needed = total distance / perimeter of one round
        double rounds = targetDistanceMeters / perimeter;

        System.out.println("The total number of rounds the athlete will run is " + rounds + " to complete 5 km");

        input.close();
    }
}
