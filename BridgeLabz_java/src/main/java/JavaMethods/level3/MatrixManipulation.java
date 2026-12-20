package main.java.JavaMethods.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: MatrixManipulation
 *
 * Explanation:
 * Performs matrix creation, addition, subtraction, multiplication, transpose,
 * and 2x2 / 3x3 determinants and inverses using static methods[cite: 11].
 */
public class MatrixManipulation {
    // Create random matrix with values in [0, 9]
    public static double[][] randomMatrix(int rows, int cols) {
        double[][] m = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                m[i][j] = (int) (Math.random() * 10);
            }
        }
        return m;
    }

    public static double[][] add(double[][] a, double[][] b) {
        int r = a.length, c = a[0].length;
        double[][] res = new double[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) res[i][j] = a[i][j] + b[i][j];
        }
        return res;
    }

    public static double[][] subtract(double[][] a, double[][] b) {
        int r = a.length, c = a[0].length;
        double[][] res = new double[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) res[i][j] = a[i][j] - b[i][j];
        }
        return res;
    }

    public static double[][] multiply(double[][] a, double[][] b) {
        int r = a.length, common = a[0].length, c = b[0].length;
        double[][] res = new double[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                double sum = 0;
                for (int k = 0; k < common; k++) sum += a[i][k] * b[k][j];
                res[i][j] = sum;
            }
        }
        return res;
    }

    public static double[][] transpose(double[][] m) {
        int r = m.length, c = m[0].length;
        double[][] t = new double[c][r];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) t[j][i] = m[i][j];
        }
        return t;
    }

    public static double determinant2x2(double[][] m) {
        return m[0][0] * m[1][1] - m[0][1] * m[1][0];
    }

    public static double determinant3x3(double[][] m) {
        double a = m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1]);
        double b = m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0]);
        double c = m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
        return a - b + c;
    }

    public static double[][] inverse2x2(double[][] m) {
        double det = determinant2x2(m);
        if (Math.abs(det) < 1e-9) return null;
        return new double[][]{
                { m[1][1] / det, -m[0][1] / det},
                {-m[1][0] / det,  m[0][0] / det}
        };
    }

    public static double[][] inverse3x3(double[][] m) {
        double det = determinant3x3(m);
        if (Math.abs(det) < 1e-9) return null;

        double[][] adj = new double[3][3];
        adj[0][0] =  (m[1][1] * m[2][2] - m[1][2] * m[2][1]);
        adj[0][1] = -(m[0][1] * m[2][2] - m[0][2] * m[2][1]);
        adj[0][2] =  (m[0][1] * m[1][2] - m[0][2] * m[1][1]);

        adj[1][0] = -(m[1][0] * m[2][2] - m[1][2] * m[2][0]);
        adj[1][1] =  (m[0][0] * m[2][2] - m[0][2] * m[2][0]);
        adj[1][2] = -(m[0][0] * m[1][2] - m[0][2] * m[1][0]);

        adj[2][0] =  (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
        adj[2][1] = -(m[0][0] * m[2][1] - m[0][1] * m[2][0]);
        adj[2][2] =  (m[0][0] * m[1][1] - m[0][1] * m[1][0]);

        double[][] inv = new double[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                inv[i][j] = adj[i][j] / det;
            }
        }
        return inv;
    }

    public static void displayMatrix(String title, double[][] m) {
        System.out.println(title);
        if (m == null) {
            System.out.println("  Singular matrix (inverse does not exist).");
            return;
        }
        for (double[] row : m) {
            for (double val : row) {
                System.out.printf("%8.2f", val);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Test 3x3 operations
        double[][] a3 = randomMatrix(3, 3);
        double[][] b3 = randomMatrix(3, 3);

        displayMatrix("Matrix A (3x3):", a3);
        displayMatrix("Matrix B (3x3):", b3);
        displayMatrix("A + B:", add(a3, b3));
        displayMatrix("A - B:", subtract(a3, b3));
        displayMatrix("A * B:", multiply(a3, b3));
        displayMatrix("Transpose(A):", transpose(a3));
        System.out.println("det(A) = " + determinant3x3(a3));
        displayMatrix("Inverse(A):", inverse3x3(a3));

        // Test 2x2 determinant & inverse
        double[][] a2 = randomMatrix(2, 2);
        displayMatrix("Matrix A2 (2x2):", a2);
        System.out.println("det(A2) = " + determinant2x2(a2));
        displayMatrix("Inverse(A2):", inverse2x2(a2));
    }
}
