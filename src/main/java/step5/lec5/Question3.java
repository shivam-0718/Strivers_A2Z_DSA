package step5.lec5;

/**
 * Given a 2D array matrix where each row is sorted in ascending order from left to right and each column is sorted in
 * ascending order from top to bottom, write an efficient algorithm to search for a specific integer target in the matrix.
 */
public class Question3 {
    // brute-force solution - same as Question 2, hence not solved here
    // Time Complexity: O(n * m)
    // Space Complexity: O(1)

    // better solution - binary search
    public boolean searchInMatrixII(int[][] matrix, int target) {
        int n = matrix.length, m = matrix[0].length;
        for(int i = 0; i < n; i++) {
            int index = bs(matrix[i], target);
            if(index != -1) {
                return true;
            }
        }
        return false;
    }

    private int bs(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while(low <= high) {
            int mid = (low + high)/2;
            if(arr[mid] == target) {
                return mid;
            } else if(arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
    // Time Complexity: O(n * log m)
    // Space Complexity: O(1)

    // optimal solution
    public boolean searchMatrixII(int[][] matrix, int target) {
        int n = matrix.length, m = matrix[0].length;
        int row = 0, col = m - 1;
        while(row < n && col >= 0) {
            if(matrix[row][col] == target) {
                return true;
            } else if(matrix[row][col] < target) {
                row++;
            } else {
                col--;
            }
        }
        return false;
    }
    // Time Complexity: O(n + m)
    // Space Complexity: O(1)
}
