package java.Arrays.level2;
/*
 * Explanation:
 * This program stores ages and heights for Amar, Akbar, and Anthony in arrays,
 * iterates through them to identify the youngest and tallest friends, prints
 * the results, and closes the Scanner stream.
 */
import java.util.Scanner;

public class YoungestAndTallestFriendsArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];

        // Read ages and heights into parallel arrays
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter " + names[i] + "'s age: ");
            ages[i] = input.nextInt();

            System.out.print("Enter " + names[i] + "'s height: ");
            heights[i] = input.nextDouble();
        }

        int youngestIndex = 0;
        int tallestIndex = 0;

        // Find minimum age and maximum height
        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        // Display results
        System.out.println("Youngest friend: " + names[youngestIndex] + " (Age: " + ages[youngestIndex] + ")");
        System.out.println("Tallest friend: " + names[tallestIndex] + " (Height: " + heights[tallestIndex] + ")");

        // Close the Scanner to release the input stream
        input.close();
    }
}
