package java.Arrays.level1;
/*
 * Explanation:
 * This program reads up to 10 positive double values into an array (stopping
 * early on 0 or a negative number), prints all stored numbers and their total,
 * and closes the Scanner stream.
 */
import java.util.Scanner;

public class StoreUntilNonPositiveSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array limited to 10 elements, running total, and write index
        double[] values = new double[10];
        double total = 0.0;
        int index = 0;

        // Read positive values until sentinel or capacity limit
        while (true) {
            if (index == 10) {
                break;
            }

            System.out.print("Enter a positive number (0 or negative to stop): ");
            double entry = input.nextDouble();

            if (entry <= 0) {
                break;
            }

            values[index] = entry;
            index++;
        }

        // Print stored numbers and compute total
        System.out.println("Stored numbers:");
        for (int i = 0; i < index; i++) {
            System.out.println(values[i]);
            total += values[i];
        }

        System.out.println("Total sum: " + total);

        // Close the Scanner to release the input stream
        input.close();
    }
}
