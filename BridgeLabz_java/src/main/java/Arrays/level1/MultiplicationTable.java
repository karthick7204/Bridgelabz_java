package java.Arrays.level1;
/*
 * Explanation:
 * This program reads an integer using Scanner, stores its multiplication table
 * from 1 to 10 in an array (using long to avoid overflow), displays each line,
 * and closes the Scanner stream.
 */
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the base number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Store multiplication products for 1 through 10
        long[] table = new long[10];
        for (int i = 1; i <= 10; i++) {
            table[i - 1] = (long) number * i;
        }

        // Display formatted results from the array
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " * " + i + " = " + table[i - 1]);
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
