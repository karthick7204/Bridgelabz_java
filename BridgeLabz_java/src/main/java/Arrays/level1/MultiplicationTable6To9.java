package java.Arrays.level1;
/*
 * Explanation:
 * This program reads an integer using Scanner, computes its multiplication
 * results for multipliers 6 through 9 into an array, prints each formatted
 * line, and closes the Scanner stream.
 */
import java.util.Scanner;

public class MultiplicationTable6To9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the target number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Store products for multipliers 6, 7, 8, and 9
        long[] multiplicationResult = new long[4];
        for (int i = 6; i <= 9; i++) {
            multiplicationResult[i - 6] = (long) number * i;
        }

        // Display formatted results
        for (int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + multiplicationResult[i - 6]);
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
