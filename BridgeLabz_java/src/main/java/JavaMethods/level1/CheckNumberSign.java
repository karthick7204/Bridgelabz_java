package java.JavaMethods.level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: CheckNumberSign
 *
 * Explanation:
 * This program reads an integer using Scanner, uses a method that returns 1
 * for positive, -1 for negative, and 0 for zero, prints the result, and closes
 * the Scanner stream.
 */
import java.util.Scanner;

public class CheckNumberSign {
    public static int checkSign(int number) {
        if (number > 0) {
            return 1;
        } else if (number < 0) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        int result = checkSign(number);
        System.out.println("Result: " + result);

        input.close();
    }
}
