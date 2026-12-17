package main.java.JavaProgrammingElements.level2;

import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read two numbers to swap
        int number1 = input.nextInt();
        int number2 = input.nextInt();

        // Use a temporary variable so number1's original value is not overwritten
        int temp = number1;
        number1 = number2;
        number2 = temp;

        System.out.println("The swapped numbers are " + number1 + " and " + number2);

        input.close();
    }
}