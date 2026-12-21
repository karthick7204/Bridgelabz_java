package main.java.JavaStrings.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: StudentScorecardGrades
 *
 * Explanation:
 * Generates 2-digit random PCM scores for N students, computes rounded total,
 * average, and percentage in a 2D array, computes grades in a 2D String
 * array using the reference grading table, and prints a tabular scorecard[cite: 11].
 */
import java.util.Scanner;

public class StudentScorecardGrades {
    // Generate 2-digit random PCM scores [10, 99] for each student
    public static int[][] generateScores(int studentCount) {
        int[][] scores = new int[studentCount][3];
        for (int i = 0; i < studentCount; i++) {
            scores[i][0] = 10 + (int) (Math.random() * 90); // Physics
            scores[i][1] = 10 + (int) (Math.random() * 90); // Chemistry
            scores[i][2] = 10 + (int) (Math.random() * 90); // Maths
        }
        return scores;
    }

    // Return 2D array: [total, roundedAverage, roundedPercentage]
    public static double[][] calculateTotalsAndPercentages(int[][] scores) {
        double[][] metrics = new double[scores.length][3];
        for (int i = 0; i < scores.length; i++) {
            int total = scores[i][0] + scores[i][1] + scores[i][2];
            double avg = total / 3.0;
            double pct = (total / 300.0) * 100.0;

            metrics[i][0] = total;
            metrics[i][1] = Math.round(avg * 100.0) / 100.0;
            metrics[i][2] = Math.round(pct * 100.0) / 100.0;
        }
        return metrics;
    }

    // Return 2D array of grades based on percentage from reference table[cite: 11]
    public static String[][] calculateGrades(double[][] metrics) {
        String[][] grades = new String[metrics.length][1];
        for (int i = 0; i < metrics.length; i++) {
            double pct = metrics[i][2];
            if (pct >= 80) {
                grades[i][0] = "A";
            } else if (pct >= 70) {
                grades[i][0] = "B";
            } else if (pct >= 60) {
                grades[i][0] = "C";
            } else if (pct >= 50) {
                grades[i][0] = "D";
            } else if (pct >= 40) {
                grades[i][0] = "E";
            } else {
                grades[i][0] = "R";
            }
        }
        return grades;
    }

    // Display scorecard in tabular format
    public static void displayScorecard(int[][] scores, double[][] metrics, String[][] grades) {
        System.out.println("Student\tPhy\tChem\tMath\tTotal\tAvg\tPct%\tGrade");
        System.out.println("----------------------------------------------------------------");
        for (int i = 0; i < scores.length; i++) {
            System.out.println((i + 1) + "\t"
                    + scores[i][0] + "\t"
                    + scores[i][1] + "\t"
                    + scores[i][2] + "\t"
                    + (int) metrics[i][0] + "\t"
                    + metrics[i][1] + "\t"
                    + metrics[i][2] + "\t"
                    + grades[i][0]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read number of students
        System.out.print("Enter number of students: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Number of students must be positive.");
            input.close();
            return;
        }

        int[][] scores = generateScores(n);
        double[][] metrics = calculateTotalsAndPercentages(scores);
        String[][] grades = calculateGrades(metrics);

        displayScorecard(scores, metrics, grades);

        // Close Scanner to release input stream
        input.close();
    }
}
