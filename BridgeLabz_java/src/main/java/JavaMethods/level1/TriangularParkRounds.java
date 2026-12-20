package java.JavaMethods.level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: TriangularParkRounds
 *
 * Explanation:
 * This program reads the three sides of a triangular park in meters, computes
 * the number of rounds needed to complete a 5 km (5000 m) run using a method,
 * prints the result, and closes the Scanner stream.
 */
import java.util.Scanner;

public class TriangularParkRounds {
    public static double calculateRounds(double side1, double side2, double side3) {
        double distanceInMeters = 5000.0;
        double perimeter = side1 + side2 + side3;
        return distanceInMeters / perimeter;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side 1 (in meters): ");
        double side1 = input.nextDouble();

        System.out.print("Enter side 2 (in meters): ");
        double side2 = input.nextDouble();

        System.out.print("Enter side 3 (in meters): ");
        double side3 = input.nextDouble();

        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            System.out.println("All sides must be positive values.");
            input.close();
            return;
        }

        double rounds = calculateRounds(side1, side2, side3);
        System.out.println("Rounds required to complete a 5 km run: " + rounds);

        input.close();
    }
}
