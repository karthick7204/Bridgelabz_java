package main.java.JavaProgrammingElements.level1;

import java.util.Scanner;

public class StudentFeeDiscount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take user input for fee and discount percentage
        System.out.print("Enter course fee (INR): ");
        double fee = input.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discountPercent = input.nextDouble();

        // Compute discount amount and final fee to pay
        double discount = (fee * discountPercent) / 100.0;
        double finalFee = fee - discount;

        // Display output
        System.out.println(
                "The discount amount is INR " + discount +
                        " and final discounted fee is INR " + finalFee
        );

        input.close();
    }
}
