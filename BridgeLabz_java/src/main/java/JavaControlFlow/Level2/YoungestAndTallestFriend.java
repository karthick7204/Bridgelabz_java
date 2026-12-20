package main.java.JavaControlFlow.Level2;
/*
 * Author: Karthick Raja
 * Date: December 19, 2026
 * Program: YoungestAndTallestFriend
 *
 * Explanation:
 * This program reads the ages and heights of three friends (Amar, Akbar, and
 * Anthony) using Scanner, determines the youngest friend and tallest friend
 * using explicit if/else-if control flow, prints both results, and closes the
 * Scanner stream.
 */
import java.util.Scanner;

public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read ages of Amar, Akbar, and Anthony
        System.out.print("Enter Amar's age: ");
        int amarAge = input.nextInt();

        System.out.print("Enter Akbar's age: ");
        int akbarAge = input.nextInt();

        System.out.print("Enter Anthony's age: ");
        int anthonyAge = input.nextInt();

        // Read heights (in cm or any consistent unit) of Amar, Akbar, and Anthony
        System.out.print("Enter Amar's height: ");
        double amarHeight = input.nextDouble();

        System.out.print("Enter Akbar's height: ");
        double akbarHeight = input.nextDouble();

        System.out.print("Enter Anthony's height: ");
        double anthonyHeight = input.nextDouble();

        // Find the youngest friend using if / else-if control flow
        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            System.out.println("The youngest friend is Amar (Age: " + amarAge + ")");
        } else if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            System.out.println("The youngest friend is Akbar (Age: " + akbarAge + ")");
        } else {
            System.out.println("The youngest friend is Anthony (Age: " + anthonyAge + ")");
        }

        // Find the tallest friend using if / else-if control flow
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            System.out.println("The tallest friend is Amar (Height: " + amarHeight + ")");
        } else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            System.out.println("The tallest friend is Akbar (Height: " + akbarHeight + ")");
        } else {
            System.out.println("The tallest friend is Anthony (Height: " + anthonyHeight + ")");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
