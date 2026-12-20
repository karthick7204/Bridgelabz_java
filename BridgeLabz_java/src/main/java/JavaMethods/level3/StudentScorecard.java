package main.java.JavaMethods.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: StudentScorecard
 *
 * Explanation:
 * Generates random 2-digit PCM marks for N students, computes rounded total,
 * average, and percentage in a 2D array, assigns grades, and prints a
 * tab-separated scorecard[cite: 10].
 */
import java.util.Scanner;

public class StudentScorecard {
    // Generate 2-digit random scores [10, 99] for Physics, Chemistry, Maths
    public static int[][] generatePCMScores(int students) {
        int[][] scores = new int[students][3];
        for (int i = 0; i < students; i++) {
            scores[i][0] = 10 + (int) (Math.random() * 90);
            scores[i][1] = 10 + (int) (Math.random() * 90);
            scores[i][2] = 10 + (int) (Math.random() * 90);
        }
        return scores;
    }

    // Column 0: total, Column 1: average, Column 2: percentage (rounded to 2 decimals)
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

    private static char gradeFromPercentage(double pct) {
        if (pct >= 80) return 'A';
        if (pct >= 70) return 'B';
        if (pct >= 60) return 'C';
        if (pct >= 50) return 'D';
        if (pct >= 40) return 'E';
        return 'R';
    }

    // Display scorecard using tabs
    public static void displayScorecard(int[][] scores, double[][] metrics) {
        System.out.println("Student\tPhy\tChem\tMath\tTotal\tAvg\tPct%\tGrade");
        for (int i = 0; i < scores.length; i++) {
            char grade = gradeFromPercentage(metrics[i][2]);
            System.out.println((i + 1) + "\t"
                    + scores[i][0] + "\t"
                    + scores[i][1] + "\t"
                    + scores[i][2] + "\t"
                    + (int) metrics[i][0] + "\t"
                    + metrics[i][1] + "\t"
                    + metrics[i][2] + "\t"
                    + grade);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Number of students must be positive.");
            input.close();
            return;
        }

        int[][] scores = generatePCMScores(n);
        double[][] metrics = calculateTotalsAndPercentages(scores);
        displayScorecard(scores, metrics);

        input.close();
    }
}
