package java.Arrays.level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: StudentGradesArrays
 *
 * Explanation:
 * This program reads Physics, Chemistry, and Maths marks for N students into
 * arrays (re-prompting on negative marks), computes percentages and grades,
 * displays each student's report, and closes the Scanner stream.
 */
import java.util.Scanner;

public class StudentGradesArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int count = input.nextInt();

        if (count <= 0) {
            System.out.println("Number of students must be positive.");
            input.close();
            return;
        }

        int[] physics = new int[count];
        int[] chemistry = new int[count];
        int[] maths = new int[count];
        double[] percentages = new double[count];
        char[] grades = new char[count];

        // Read marks and validate non-negative values
        for (int i = 0; i < count; i++) {
            System.out.print("Enter Physics marks for student " + (i + 1) + ": ");
            int p = input.nextInt();

            System.out.print("Enter Chemistry marks for student " + (i + 1) + ": ");
            int c = input.nextInt();

            System.out.print("Enter Maths marks for student " + (i + 1) + ": ");
            int m = input.nextInt();

            if (p < 0 || c < 0 || m < 0) {
                System.out.println("Marks cannot be negative. Please enter positive values.");
                i--;
                continue;
            }

            physics[i] = p;
            chemistry[i] = c;
            maths[i] = m;
        }

        // Calculate percentage and grade using the grading scale
        for (int i = 0; i < count; i++) {
            percentages[i] = (physics[i] + chemistry[i] + maths[i]) / 3.0;

            if (percentages[i] >= 80) {
                grades[i] = 'A';
            } else if (percentages[i] >= 70) {
                grades[i] = 'B';
            } else if (percentages[i] >= 60) {
                grades[i] = 'C';
            } else if (percentages[i] >= 50) {
                grades[i] = 'D';
            } else if (percentages[i] >= 40) {
                grades[i] = 'E';
            } else {
                grades[i] = 'R';
            }
        }

        // Display student records
        for (int i = 0; i < count; i++) {
            System.out.printf("Student %d -> P: %d, C: %d, M: %d, Percentage: %.2f%%, Grade: %c%n",
                    i + 1, physics[i], chemistry[i], maths[i], percentages[i], grades[i]);
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
