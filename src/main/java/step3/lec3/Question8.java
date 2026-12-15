package step3.lec3;

/**
 * Given an N * N 2D integer matrix, rotate the matrix by 90 degrees clockwise.
 * The rotation must be done in place, meaning the input 2D matrix must be modified directly.
 */
public class Question8 {
    // brute-force solution
    public static void rotateTheMatrix(int[][] matrix) {
        int n = matrix.length;
        int[][] ans = new int[n][n];

        // as per logic, matrix[i][j] must be placed in ans[j][n - 1 - i]
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                int var = matrix[i][j];
                ans[j][n - 1 - i] = var;
            }
        }

        // placing the rotated matrix elements into actual matrix
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                matrix[i][j] = ans[i][j];
            }
        }
    }
    // Time Complexity: O(N*N) + O(N*N)
    // Space Complexity: O(N*N) (took the extra space for storing the rotated matrix elements)

    // optimal solution
    public static void rotateMatrix(int[][] matrix) {
        int n = matrix.length;

        // transpose the square matrix
        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // reverse the row of the transposed matrix
        for(int i = 0; i < n; i++) {
            int[] row = matrix[i]; // fetching the row i from the matrix
            reverseTheArray(row);
        }
    }

    private static void reverseTheArray(int[] arr) {
        int i = 0, j = arr.length - 1;
        while(i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
    // Time Complexity: O(N*N) + O(N*N) + O(N*N) (to linearly iterate, find the transpose of the matrix and find the reverse of each row)
    // Space Complexity: O(1)
}
