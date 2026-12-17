package main.java.JavaProgrammingElements.level1;

import java.util.Scanner;

public class SideOfSquare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read perimeter from user
        System.out.print("Enter perimeter of the square: ");
        double perimeter = input.nextDouble();

        // Calculate side length
        double side = perimeter / 4.0;

        // Display result
        System.out.println(
                "The length of the side is " + side +
                        " whose perimeter is " + perimeter
        );

        input.close();
    }
}
