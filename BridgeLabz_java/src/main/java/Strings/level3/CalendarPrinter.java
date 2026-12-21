package main.java.JavaStrings.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: CalendarPrinter
 *
 * Explanation:
 * Displays a formatted monthly calendar for user-supplied month and year
 * using month/day arrays, Gregorian leap-year logic, and Gregorian first-day
 * calculation.
 */
import java.util.Scanner;

public class CalendarPrinter {
    private static final String[] MONTH_NAMES = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    };

    private static final int[] MONTH_DAYS = {
            31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
    };

    // Get month name from 1-based month
    public static String getMonthName(int month) {
        return MONTH_NAMES[month - 1];
    }

    // Gregorian leap-year check
    public static boolean isLeapYear(int year) {
        if (year < 1582) {
            return false;
        }
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    // Get number of days in month, accounting for leap February
    public static int getDaysInMonth(int month, int year) {
        if (month == 2 && isLeapYear(year)) {
            return 29;
        }
        return MONTH_DAYS[month - 1];
    }

    // Gregorian day-of-week formula (0 = Sun .. 6 = Sat)
    public static int getDayOfWeek(int m, int d, int y) {
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        return (d + x + (31 * m0) / 12) % 7;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read month and year
        System.out.print("Enter month (1-12): ");
        int month = input.nextInt();

        System.out.print("Enter year: ");
        int year = input.nextInt();

        if (month < 1 || month > 12) {
            System.out.println("Invalid month.");
            input.close();
            return;
        }

        int days = getDaysInMonth(month, year);
        int startDay = getDayOfWeek(month, 1, year);

        // Print header
        System.out.println("   " + getMonthName(month) + " " + year);
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        // First loop: indentation up to starting weekday
        for (int i = 0; i < startDay; i++) {
            System.out.print("    ");
        }

        // Second loop: days formatted with %3d, newline after Saturday
        for (int day = 1; day <= days; day++) {
            System.out.printf("%3d ", day);
            if ((startDay + day) % 7 == 0) {
                System.out.println();
            }
        }
        System.out.println();

        // Close Scanner to release input stream
        input.close();
    }
}
