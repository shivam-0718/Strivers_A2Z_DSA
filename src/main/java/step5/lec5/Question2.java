package step5.lec5;

/**
 * Given a 2-D array mat where the elements of each row are sorted in non-decreasing order, and the first element of a
 * row is greater than the last element of the previous row (if it exists), and an integer target,
 * determine if the target exists in the given mat or not.
 */
public class Question2 {
    // brute-force solution
    public boolean searchInMatrix(int[][] mat, int target) {
        int n = mat.length, m = mat[0].length;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(mat[i][j] == target) {
                    return true;
                }
            }
        }
        return false;
    }
    // Time Complexity: O(n * m)
    // Space Complexity: O(1)

    // better solution - Binary Search
    public boolean searchInAMatrix(int[][] mat, int target) {
        int n = mat.length, m = mat[0].length;
        for(int i = 0; i < n; i++) {
            if(mat[i][0] <= target && target <= mat[i][m - 1]) { // checking first if the target lies between starting element and ending element of the row
                return binarySearch(mat[i], target);
            }
        }
        return false;
    }

    private boolean binarySearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while(low <= high) {
            int mid = (low + high)/2;
            if(arr[mid] == target) {
                return true;
            } else if(arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return false;
    }
    // Time Complexity: O(n + log m) (rows are traversed in O(n) times; binary search is only applied to one row where target exists)
    // Space Complexity: O(1)

    // optimal solution
    public boolean searchMatrix(int[][] mat, int target) {
        int n = mat.length, m = mat[0].length;
        int low = 0, high = n * m - 1;

        while(low <= high) {
            int mid = (low + high)/2;
            int row = mid / m;
            int col = mid % m;
            if(mat[row][col] == target) {
                return true;
            } else if(mat[row][col] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return false;
    }
    // Time Complexity: O(log (n + m))
    // Space Complexity: O(1)
}
