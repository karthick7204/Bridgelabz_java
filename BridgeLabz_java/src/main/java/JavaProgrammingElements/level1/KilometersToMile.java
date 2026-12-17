package main.java.JavaProgrammingElements.level1;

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
