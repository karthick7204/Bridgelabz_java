package java.Arrays.level1;
/*
 * Explanation:
 * This program reads the heights of 11 football players into a double array
 * using Scanner, sums them, calculates and prints the mean height, and closes
 * the Scanner stream.
 */
import java.util.Scanner;

public class FootballTeamMeanHeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array of 11 player heights
        double[] heights = new double[11];
        double sum = 0.0;

        // Read heights and accumulate total
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            heights[i] = input.nextDouble();
            sum += heights[i];
        }
        // Compute and print mean height
        double mean = sum / heights.length;
        System.out.println("Mean height of the football team: " + mean);

        // Close the Scanner to release the input stream
        input.close();
    }
}
