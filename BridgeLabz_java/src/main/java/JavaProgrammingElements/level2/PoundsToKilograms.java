package main.java.JavaProgrammingElements.level2;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: PoundsToKilograms
 *
 * Explanation:
 * This program reads a weight in pounds using Scanner, converts it to
 * kilograms using the 2.2 multiplier, prints both measurements, and closes
 * the Scanner stream.
 */
import java.util.Scanner;

public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read weight in pounds
        double weightInPounds = input.nextDouble();

        // Convert using the hint factor: 1 pound = 2.2 kg
        double weightInKg = weightInPounds * 2.2;

        System.out.println("The weight of the person in pound is " + weightInPounds +
                " and in kg is " + weightInKg);

        input.close();
    }
}
