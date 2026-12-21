package main.java.JavaStrings.Level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: ArrayIndexOutOfBoundsDemo
 *
 * Explanation:
 * Reads an array of names, demonstrates accessing an index beyond the array
 * length, and catches ArrayIndexOutOfBoundsException / RuntimeException.
 */
import java.util.Scanner;

public class ArrayIndexOutOfBoundsDemo {
    // Generate ArrayIndexOutOfBoundsException
    public static void generateException(String[] names) {
        System.out.println(names[names.length]);
    }

    // Handle ArrayIndexOutOfBoundsException and generic RuntimeException
    public static void handleException(String[] names) {
        try {
            System.out.println(names[names.length]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e);
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read 3 names into an array
        String[] names = new String[3];
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = input.next();
        }

        // Uncomment generateException(names) to observe the uncaught crash
        // generateException(names);

        handleException(names);

        // Close the Scanner to release the input stream
        input.close();
    }
}
