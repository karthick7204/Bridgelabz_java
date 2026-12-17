package main.java.JavaProgrammingElements.level2;

import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read principal amount, annual rate of interest, and time period
        double principal = input.nextDouble();
        double rate = input.nextDouble();
        double time = input.nextDouble();

        // Formula: Simple Interest = (Principal * Rate * Time) / 100
        double simpleInterest = (principal * rate * time) / 100.0;

        System.out.println("The Simple Interest is " + simpleInterest +
                " for Principal " + principal +
                ", Rate of Interest " + rate +
                " and Time " + time);

        input.close();
    }
}
