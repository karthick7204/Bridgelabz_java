package main.java.JavaMethods.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: NumberCheckerFactorsAndTypes
 *
 * Explanation:
 * Utility class with static methods to find factors, greatest factor, sum,
 * product, cube product (using Math.pow), and classify Perfect, Abundant,
 * Deficient, and Strong numbers.
 */
import java.util.Scanner;

public class NumberCheckerFactorsAndTypes {
    // Find factors in two loops (count first, then fill array)
    public static int[] findFactors(int number) {
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index++] = i;
            }
        }
        return factors;
    }

    // Find the greatest proper factor (excluding the number itself)
    public static int greatestFactor(int[] factors, int number) {
        int greatest = 1;
        for (int f : factors) {
            if (f < number && f > greatest) {
                greatest = f;
            }
        }
        return greatest;
    }

    // Sum of factors using the factors array
    public static long sumOfFactors(int[] factors) {
        long sum = 0;
        for (int f : factors) {
            sum += f;
        }
        return sum;
    }

    // Product of factors using the factors array
    public static long productOfFactors(int[] factors) {
        long product = 1;
        for (int f : factors) {
            product *= f;
        }
        return product;
    }

    // Product of cubes of factors using Math.pow()
    public static double productOfCubeOfFactors(int[] factors) {
        double product = 1.0;
        for (int f : factors) {
            product *= Math.pow(f, 3);
        }
        return product;
    }

    // Helper: sum of proper divisors (excluding the number itself)
    private static long properDivisorsSum(int number) {
        if (number <= 1) {
            return 0;
        }
        long sum = 0;
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }
        return sum;
    }

    // Perfect number: sum of proper divisors == number
    public static boolean isPerfectNumber(int number) {
        return number > 0 && properDivisorsSum(number) == number;
    }

    // Abundant number: sum of proper divisors > number
    public static boolean isAbundantNumber(int number) {
        return number > 0 && properDivisorsSum(number) > number;
    }

    // Deficient number: sum of proper divisors < number
    public static boolean isDeficientNumber(int number) {
        return number > 0 && properDivisorsSum(number) < number;
    }

    // Helper: factorial for Strong number check
    private static long factorial(int n) {
        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // Strong number: sum of factorials of digits == number
    public static boolean isStrongNumber(int number) {
        if (number <= 0) {
            return false;
        }
        int temp = number;
        long sum = 0;
        while (temp != 0) {
            sum += factorial(temp % 10);
            temp /= 10;
        }
        return sum == number;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user and read positive integer
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
            input.close();
            return;
        }

        // Compute factor metrics
        int[] factors = findFactors(number);

        // Display factors and calculated metrics
        System.out.print("Factors: ");
        for (int i = 0; i < factors.length; i++) {
            System.out.print(factors[i] + (i + 1 < factors.length ? ", " : ""));
        }
        System.out.println();

        System.out.println("Greatest proper factor: " + greatestFactor(factors, number));
        System.out.println("Sum of factors: " + sumOfFactors(factors));
        System.out.println("Product of factors: " + productOfFactors(factors));
        System.out.println("Product of cube of factors: " + productOfCubeOfFactors(factors));

        // Display classifications
        System.out.println("Is Perfect number: " + isPerfectNumber(number));
        System.out.println("Is Abundant number: " + isAbundantNumber(number));
        System.out.println("Is Deficient number: " + isDeficientNumber(number));
        System.out.println("Is Strong number: " + isStrongNumber(number));

        // Close Scanner to release input stream
        input.close();
    }
}
