package arrays;

import java.util.Arrays;

/** Two-dimensional and jagged arrays. */
public class RaghulMatrix {
    static int[][] multiply(int[][] a, int[][] b) {
        int[][] result = new int[a.length][b[0].length];
        for (int r = 0; r < a.length; r++)
            for (int k = 0; k < b.length; k++)
                for (int c = 0; c < b[0].length; c++)
                    result[r][c] += a[r][k] * b[k][c];
        return result;
    }

    static int[][] pascal(int rows) {
        int[][] triangle = new int[rows][];
        for (int r = 0; r < rows; r++) {
            triangle[r] = new int[r + 1]; // each row has its own length
            triangle[r][0] = triangle[r][r] = 1;
            for (int c = 1; c < r; c++) triangle[r][c] = triangle[r - 1][c - 1] + triangle[r - 1][c];
        }
        return triangle;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(multiply(new int[][]{{1, 2, 0}, {0, 1, 3}}, new int[][]{{2, 1}, {1, 0}, {4, 2}})));
        for (int[] row : pascal(6)) System.out.println(Arrays.toString(row));
    }
}
