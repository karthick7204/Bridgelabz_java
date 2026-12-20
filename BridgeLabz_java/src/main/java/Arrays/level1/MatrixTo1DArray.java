package java.Arrays.level1;
/*
 * Explanation:
 * This program reads dimensions for a 2D matrix, populates it using nested
 * loops, copies all elements row-by-row into a 1D array, prints the 1D array,
 * and closes the Scanner stream.
 */
import java.util.Scanner;

public class MatrixTo1DArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read matrix dimensions
        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = input.nextInt();

        if (rows <= 0 || columns <= 0) {
            System.out.println("Error: Rows and columns must be positive.");
            input.close();
            return;
        }

        // Create and populate the 2D matrix
        int[][] matrix = new int[rows][columns];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                System.out.print("Enter element [" + r + "][" + c + "]: ");
                matrix[r][c] = input.nextInt();
            }
        }

        // Copy 2D matrix into a 1D array
        int[] array = new int[rows * columns];
        int index = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                array[index++] = matrix[r][c];
            }
        }

        // Display the copied 1D array
        System.out.print("1D Array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + (i + 1 < array.length ? " " : ""));
        }
        System.out.println();

        // Close the Scanner to release the input stream
        input.close();
    }
}
