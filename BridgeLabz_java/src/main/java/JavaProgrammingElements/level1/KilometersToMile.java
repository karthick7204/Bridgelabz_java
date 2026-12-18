package main.java.JavaProgrammingElements.level1;
/*
 * Author: Karthick Raja
 * Date: December 17, 2026
 * Program: KilometersToMile
 *
 * Explanation:
 * This program reads a distance in kilometers from the user using Scanner,
 * converts it to miles by dividing by 1.6 (assuming 1 mile = 1.6 km), prints
 * the converted distance along with the original input, and closes the
 * Scanner stream.
 */
import java.util.Scanner;

public class KilometersToMile {
    public static void main(String[] args) {
        // Create Scanner object to read input from the keyboard
        Scanner input = new Scanner(System.in);

        // Declare variable km as double and read user input
        double km;
        System.out.print("Enter distance in kilometers: ");
        km = input.nextDouble();

        // Convert kilometers to miles (1 mile = 1.6 km)
        double miles = km / 1.6;

        // Display the result
        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");

        input.close();
    }
}
