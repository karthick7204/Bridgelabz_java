package main.java.JavaMethods.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: FootballTeamHeights
 *
 * Explanation:
 * Generates 11 random player heights in cm (150-250) and computes sum, mean,
 * shortest, and tallest heights using static methods.
 */
public class FootballTeamHeights {
    // Method to calculate the sum of all heights in the array
    public static int sumHeights(int[] heights) {
        int sum = 0;
        for (int h : heights) {
            sum += h;
        }
        return sum;
    }

    // Method to calculate the mean height of the team
    public static double meanHeight(int[] heights) {
        return (double) sumHeights(heights) / heights.length;
    }

    // Method to find the shortest height in the array
    public static int shortestHeight(int[] heights) {
        int min = heights[0];
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] < min) {
                min = heights[i];
            }
        }
        return min;
    }

    // Method to find the tallest height in the array
    public static int tallestHeight(int[] heights) {
        int max = heights[0];
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > max) {
                max = heights[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        // Create an array of 11 players with random heights in [150, 250] cm
        int[] heights = new int[11];
        for (int i = 0; i < heights.length; i++) {
            heights[i] = 150 + (int) (Math.random() * 101);
        }

        // Display generated heights and computed statistics
        System.out.print("Heights (cm): ");
        for (int i = 0; i < heights.length; i++) {
            System.out.print(heights[i] + (i + 1 < heights.length ? ", " : ""));
        }
        System.out.println();

        System.out.println("Shortest height: " + shortestHeight(heights) + " cm");
        System.out.println("Tallest height:  " + tallestHeight(heights) + " cm");
        System.out.printf("Mean height:     %.2f cm%n", meanHeight(heights));
    }
}
