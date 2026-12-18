/*
 * Author: Karthick Raja
 * Date: December 17, 2026
 * Program: CourseDiscount
 *
 * Explanation:
 * This program initializes a course fee (125000.0 INR) and discount
 * percentage (10.0%), calculates the discount amount using
 * (fee * discountPercent) / 100.0, subtracts it from the original fee to
 * get the final fee, and prints both amounts to the console.
 */
package main.java.JavaProgrammingElements.level1;
public class CourseDiscount {
    public static void main(String[] args) {
        // Assign course fee and discount percentage
        double fee = 125000.0;
        double discountPercent = 10.0;

        // Compute discount amount and final discounted fee
        double discount = (fee * discountPercent) / 100.0;
        double finalFee = fee - discount;

        // Display the discount amount and final fee to pay
        System.out.println(
                "The discount amount is INR " + discount +
                        " and final discounted fee is INR " + finalFee
        );
    }
}
