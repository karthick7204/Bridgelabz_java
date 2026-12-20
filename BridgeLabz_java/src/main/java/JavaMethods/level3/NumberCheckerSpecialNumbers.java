package main.java.JavaMethods.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: NumberCheckerSpecialNumbers
 *
 * Explanation:
 * Utility class with static methods to check Prime, Neon, Spy, Automorphic,
 * and Buzz numbers.
 */
import java.util.Scanner;

public class NumberCheckerSpecialNumbers {
    // Prime check: integer > 1 with no divisors other than 1 and itself
    public static boolean isPrime(long number) {
        if (number <= 1) {
            return false;
        }
        for (long i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Neon number: sum of digits of (number^2) equals number
    public static boolean isNeonNumber(long number) {
        if (number < 0) {
            return false;
        }
        long square = number * number;
        int sum = 0;
        while (square != 0) {
            sum += square % 10;
            square /= 10;
        }
        return sum == number;
    }

    // Spy number: sum of digits equals product of digits
    public static boolean isSpyNumber(long number) {
        long n = Math.abs(number);
        if (n == 0) {
            return true;
        }
        int sum = 0;
        long product = 1;
        while (n != 0) {
            int digit = (int) (n % 10);
            sum += digit;
            product *= digit;
            n /= 10;
        }
        return sum == product;
    }

    // Automorphic number: square ends with the number itself
    public static boolean isAutomorphic(long number) {
        if (number < 0) {
            return false;
        }
        long square = number * number;
        long temp = number;
        long mod = 1;
        while (temp != 0) {
            mod *= 10;
            temp /= 10;
        }
        return (square % mod) == number;
    }

    // Buzz number: divisible by 7 or ends with 7
    public static boolean isBuzzNumber(long number) {
        return (number % 7 == 0) || (Math.abs(number) % 10 == 7);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user and read input integer
        System.out.print("Enter a number: ");
        long number = input.nextLong();

        // Display all number classifications
        System.out.println("Is Prime number: " + isPrime(number));
        System.out.println("Is Neon number: " + isNeonNumber(number));
        System.out.println("Is Spy number: " + isSpyNumber(number));
        System.out.println("Is Automorphic number: " + isAutomorphic(number));
        System.out.println("Is Buzz number: " + isBuzzNumber(number));

        // Close Scanner to release input stream
        input.close();
    }
}
