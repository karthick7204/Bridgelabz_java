package mainjava.Arrays.level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: StudentGrades2D
 *
 * Explanation:
 * This program stores Physics, Chemistry, and Maths marks for N students in a
 * 2D array (re-prompting on negative marks), computes percentages and grades
 * from the 2D array, displays results, and closes the Scanner stream.
 */
import java.util.Scanner;

public class StudentGrades2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int count = input.nextInt();

        if (count <= 0) {
            System.out.println("Number of students must be positive.");
            input.close();
            return;
        }

        // Columns: 0 = Physics, 1 = Chemistry, 2 = Maths
        int[][] marks = new int[count][3];
        double[] percentages = new double[count];
        char[] grades = new char[count];

        // Read marks into 2D array with negative-value validation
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

            marks[i][0] = p;
            marks[i][1] = c;
            marks[i][2] = m;
        }

        // Compute percentage and grade from the 2D array
        for (int i = 0; i < count; i++) {
            percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;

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
            System.out.println("Student " + (i + 1) + " -> P: " + marks[i][0]
                    + ", C: " + marks[i][1]
                    + ", M: " + marks[i][2]
                    + ", Percentage: " + percentages[i] + "%"
                    + ", Grade: " + grades[i]);
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
