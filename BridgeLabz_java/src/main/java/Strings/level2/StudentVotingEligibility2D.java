package main.java.JavaStrings.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: StudentVotingEligibility2D
 *
 * Explanation:
 * Generates random 2-digit ages for n students (defaulting to 10 when
 * prompted), builds a 2D [age, canVote] table validating negative ages, and
 * displays results in a tabular format.
 */
import java.util.Scanner;

public class StudentVotingEligibility2D {
    // Generate random 2-digit ages [10, 99] for n students
    public static int[] generateRandomAges(int n) {
        int[] ages = new int[n];
        for (int i = 0; i < n; i++) {
            ages[i] = 10 + (int) (Math.random() * 90);
        }
        return ages;
    }

    // Build 2D String array: [age, "true"/"false"]
    public static String[][] evaluateVotingEligibility(int[] ages) {
        String[][] table = new String[ages.length][2];
        for (int i = 0; i < ages.length; i++) {
            table[i][0] = String.valueOf(ages[i]);
            if (ages[i] < 0) {
                table[i][1] = "false";
            } else {
                table[i][1] = String.valueOf(ages[i] >= 18);
            }
        }
        return table;
    }

    // Display 2D table in tabular format
    public static void displayTable(String[][] table) {
        System.out.println("Student\tAge\tCanVote");
        System.out.println("-----------------------");
        for (int i = 0; i < table.length; i++) {
            System.out.println((i + 1) + "\t" + table[i][0] + "\t" + table[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read number of students (10 for the class exercise)
        System.out.print("Enter number of students (e.g. 10): ");
        int count = input.nextInt();

        if (count <= 0) {
            System.out.println("Number of students must be positive.");
            input.close();
            return;
        }

        int[] ages = generateRandomAges(count);
        String[][] eligibilityTable = evaluateVotingEligibility(ages);
        displayTable(eligibilityTable);

        // Close Scanner to release input stream
        input.close();
    }
}
