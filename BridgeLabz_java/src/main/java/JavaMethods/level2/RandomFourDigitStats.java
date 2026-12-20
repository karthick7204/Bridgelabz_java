package main.java.JavaMethods.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: RandomFourDigitStats
 *
 * Explanation:
 * This program generates five 4-digit random numbers using Math.random(),
 * computes their average, minimum, and maximum via findAverageMinMax, and
 * prints the results.
 */
public class RandomFourDigitStats {
    // Method to generate an array of 4-digit random numbers (1000 to 9999)
    public int[] generate4DigitRandomArray(int size) {
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            // Scale Math.random() [0.0, 1.0) to range [1000, 9999]
            numbers[i] = 1000 + (int) (Math.random() * 9000);
        }
        return numbers;
    }

    // Method to calculate average, minimum, and maximum of an array
    public double[] findAverageMinMax(int[] numbers) {
        int min = numbers[0];
        int max = numbers[0];
        long sum = 0;

        // Loop through all numbers to compute sum, min, and max
        for (int num : numbers) {
            sum += num;
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        // Calculate average using floating-point division
        double average = (double) sum / numbers.length;
        return new double[]{average, min, max};
    }

    public static void main(String[] args) {
        RandomFourDigitStats stats = new RandomFourDigitStats();

        // Generate 5 random 4-digit numbers
        int[] randomNumbers = stats.generate4DigitRandomArray(5);

        // Display the generated numbers
        System.out.print("Generated numbers: ");
        for (int i = 0; i < randomNumbers.length; i++) {
            System.out.print(randomNumbers[i] + (i + 1 < randomNumbers.length ? ", " : ""));
        }
        System.out.println();

        // Compute and display average, minimum, and maximum
        double[] results = stats.findAverageMinMax(randomNumbers);
        System.out.println("Average: " + results[0]);
        System.out.println("Minimum: " + results[1]);
        System.out.println("Maximum: " + results[2]);
    }
}
