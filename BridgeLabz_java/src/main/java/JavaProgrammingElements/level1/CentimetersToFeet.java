package main.java.JavaProgrammingElements.level1;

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
