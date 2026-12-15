package step3.lec3;

/**
 * Given an m x n integer matrix, if an element is 0, set its entire row and column to 0. You must do it in place.
 */
public class Question9 {
    //brute-force solution
    public static void setTheZeroes(int[][] matrix) {
        int n = matrix.length; // n rows
        int m = matrix[0].length; // m columns

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(matrix[i][j] == 0) {
                    //mark the rows and columns which need to be marked as zero <=> matrix[i][j] == 0
                    markRow(i, matrix);
                    markCol(j, matrix);
                }
            }
        }

        //  Replace the placeholder values with zero
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(matrix[i][j] == -1) {
                    matrix[i][j] = 0;
                }
            }
        }
    }

    // Helper to mark the given row with placeholder values
    private static void markRow(int i, int[][] matrix) {
        // row is constant, need to mark the elements within the same row
        int m = matrix[0].length;
        for(int j = 0; j < m; j++) {
            if(matrix[i][j] != 0) {
                matrix[i][j] = -1;
            }
        }
    }

    // Helper to mark the given col with placeholder values
    private static void markCol(int j, int[][] matrix) {
        // col is constant, need to mark the elements within the same col
        int n = matrix.length;
        for(int i = 0; i < n; i++) {
            if(matrix[i][j] != 0) {
                matrix[i][j] = -1;
            }
        }
    }
    // Time Complexity ~O(N^3)
    // Space Complexity: O(1)

    // Better solution
    public void setZeroesMatrix(int[][] matrix) {
        int n = matrix.length; // row
        int m = matrix[0].length; // col

        int[] row = new int[n]; // row markers -> to mark the respective ith row as 1 if matrix[i][j] == 0
        int[] col = new int[m]; // column markers -> to mark the respective jth col as 1 if matrix[i][j] == 0

        // Step 1: Mark rows and columns where 0s are found
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(matrix[i][j] == 0) {
                    row[i] = 1;
                    col[j] = 1;
                }
            }
        }

        // Step 2: Set cells to 0 if their row or column was marked
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(row[i] == 1 || col[j] == 1) {
                    matrix[i][j] = 0;
                }
            }
        }
    }
    // Time Complexity: O(m * n) (visiting matrix 2 times: once to mark rows and columns and once to set the zeroes.)
    // Space Complexity: O(m + n) (using 2 extra arrays: one for row marking and col marking)

    // Optimal solution
    public static void setZeroes(int[][] matrix) {
        //column -> matrix[0][j] -> as column keeps on changing -> used for marking the columns
        //row -> matrix[i][0] -> as row keeps on changing -> used for marking rows
        int n = matrix.length; // row
        int m = matrix[0].length; // col
        int col0 = 1; //flag for first column

        // Step 1: Use 1st row and 1st column as markers
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(matrix[i][j] == 0) {
                    matrix[i][0] = 0; // mark the ith row
                    if(j != 0) {
                        matrix[0][j] = 0; // mark the jth column
                    } else {
                        col0 = 0; // special case: first column
                    }
                }
            }
        }

        // Step 2: Update the inner matrix (excluding first row & column as these are column marker & row marker)
        for(int i = 1; i < n; i++) {
            for(int j = 1; j < m; j++) {
                if(matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // Step 3: Update the first row (based on matrix[0][0])
        if(matrix[0][0] == 0) {
            for(int j = 0; j < m; j++) {
                matrix[0][j] = 0;
            }
        }

        // Step 4: Update the first column (based on col0 variable)
        if(col0 == 0) {
            for(int i = 0; i < n; i++) {
                matrix[i][0] = 0;
            }
        }
    }
    // Time Complexity: O(m * n) (traverse every element in the matrix)
    // Space Complexity: O(1)
}
