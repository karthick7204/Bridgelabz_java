package main.java.JavaMethods.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: FriendsAgeHeightMethods
 *
 * Explanation:
 * This program stores ages and heights for Amar, Akbar, and Anthony in arrays
 * and finds the youngest and tallest friends via dedicated methods.
 */
import java.util.Scanner;

public class FriendsAgeHeightMethods {
    // Method to return the index of the youngest friend (smallest age)
    public static int findYoungestIndex(int[] ages) {
        int minIndex = 0;
        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < ages[minIndex]) {
                minIndex = i;
            }
        }
        return minIndex;
    }

    // Method to return the index of the tallest friend (largest height)
    public static int findTallestIndex(double[] heights) {
        int maxIndex = 0;
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > heights[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Parallel arrays for friend names, ages, and heights
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];

        // Read age and height for each friend
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter " + names[i] + "'s age: ");
            ages[i] = input.nextInt();

            System.out.print("Enter " + names[i] + "'s height: ");
            heights[i] = input.nextDouble();
        }

        // Identify youngest and tallest friend indices using methods
        int youngestIdx = findYoungestIndex(ages);
        int tallestIdx = findTallestIndex(heights);

        // Display the results
        System.out.println("Youngest friend: " + names[youngestIdx] + " (Age: " + ages[youngestIdx] + ")");
        System.out.println("Tallest friend: " + names[tallestIdx] + " (Height: " + heights[tallestIdx] + ")");

        // Close the Scanner to release the input stream
        input.close();
    }
}
