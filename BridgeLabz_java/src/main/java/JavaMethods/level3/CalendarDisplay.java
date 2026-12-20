package main.java.JavaMethods.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: CalendarDisplay
 *
 * Explanation:
 * Prompts for month and year, computes month name, day count (with leap-year
 * Feb handling), and starting weekday via Gregorian formulas, and prints the
 * formatted calendar[cite: 8].
 */
import java.util.Scanner;

public class CalendarDisplay {
    private static final String[] MONTHS = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    };

    private static final int[] DAYS_IN_MONTH = {
            31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
    };

    // Return month name for 1-based month
    public static String getMonthName(int month) {
        return MONTHS[month - 1];
    }

    // Leap year check for Gregorian calendar
    public static boolean isLeapYear(int year) {
        if (year < 1582) return false;
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    // Return number of days in the given month and year
    public static int getDaysInMonth(int month, int year) {
        if (month == 2 && isLeapYear(year)) {
            return 29;
        }
        return DAYS_IN_MONTH[month - 1];
    }

    // Compute day of week (0 = Sun .. 6 = Sat) for day d of month m, year y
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

        // Print calendar header
        System.out.println("   " + getMonthName(month) + " " + year);
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        // First loop: indent up to the first weekday
        for (int i = 0; i < startDay; i++) {
            System.out.print("    ");
        }

        // Second loop: print days right-justified in width 3, wrap after Saturday
        for (int day = 1; day <= days; day++) {
            System.out.printf("%3d ", day);
            if ((startDay + day) % 7 == 0) {
                System.out.println();
            }
        }
        System.out.println();

        input.close();
    }
}
