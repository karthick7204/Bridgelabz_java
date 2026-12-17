package main.java.JavaProgrammingElements.level2;

import java.util.Scanner;

public class DoubleOpt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read three floating-point (double) operands
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();

        // Same precedence rules apply as integers, but division and remainder preserve decimals
        double op1 = a + b * c; // (b * c) first, then + a
        double op2 = a * b + c; // (a * b) first, then + c
        double op3 = c + a / b; // Floating-point (a / b) first, then + c
        double op4 = a % b + c; // Floating-point remainder (a % b) first, then + c

        System.out.println("The results of Double Operations are " + op1 + ", " + op2 + ", " + op3 + ", and " + op4);

        input.close();
    }
}
