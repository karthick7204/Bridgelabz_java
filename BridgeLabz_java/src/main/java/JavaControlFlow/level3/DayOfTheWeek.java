package main.java.JavaControlFlow.Level2;
/*
 * Author: Karthick Raja
 * Date: December 19, 2026
 * Program: DayOfWeek
 *
 * Explanation:
 * This program reads three integer command-line arguments (month m, day d,
 * and year y), validates argument count and basic date bounds, computes the
 * Gregorian day of the week (0 = Sunday .. 6 = Saturday) using the given
 * integer-division formulas, and prints the resulting day index.
 */
public class DayOfTheWeek {
    public static void main(String[] args) {
        // Require exactly three command-line arguments: month, day, and year
        if (args.length < 3) {
            System.out.println("Usage: java DayOfWeek <month> <day> <year>");
            return;
        }

        // Parse command-line arguments as integers (using long-safe intermediate arithmetic if needed)
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Basic range validation for month and day
        if (m < 1 || m > 12 || d < 1 || d > 31) {
            System.out.println("Invalid month must be 1-12 and day must be 1-31.");
            return;
        }

        // Apply Gregorian calendar formulas (integer division)
        long y0 = (long) y - (14L - m) / 12L;
        long x = y0 + y0 / 4L - y0 / 100L + y0 / 400L;
        long m0 = (long) m + 12L * ((14L - m) / 12L) - 2L;
        int d0 = (int) (((long) d + x + (31L * m0) / 12L) % 7L);

        // Print the numeric day code (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
        System.out.println(d0);
    }
}
