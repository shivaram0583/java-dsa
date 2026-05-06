package arrays;

import java.util.Arrays;

/**
 * Introduces two-dimensional arrays, traversal, and transpose for matrix-style questions.
 */
public class MatrixGuide {

    /**
     * Prints a rectangular matrix row by row.
     */
    public static void printMatrix(int[][] matrix) {
        // Print each row in readable array form.
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    /**
     * Builds the transpose of a rectangular matrix.
     */
    public static int[][] transpose(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] transposed = new int[cols][rows];

        // Swap row and column positions.
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                transposed[col][row] = matrix[row][col];
            }
        }

        return transposed;
    }

    /**
     * Demonstrates matrix creation, access, update, traversal, and transpose.
     */
    public static void main(String[] args) {
        // Create a 3x3 grid.
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Print the matrix.
        System.out.println("Original matrix:");
        printMatrix(grid);

        // Access and update a single cell.
        System.out.println("Cell (1, 2): " + grid[1][2]);
        grid[2][1] = 80;

        // Traverse row and column positions.
        System.out.println("Visited cells:");
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                System.out.println("grid[" + row + "][" + col + "] = " + grid[row][col]);
            }
        }

        // Build and print a transpose.
        System.out.println("Transposed matrix:");
        printMatrix(transpose(grid));
    }
}