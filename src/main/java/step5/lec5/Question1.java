package step5.lec5;

/**
 * Given a non-empty grid mat consisting of only 0s and 1s, where all the rows are sorted in ascending order,
 * find the index of the row with the maximum number of ones.
 * If two rows have the same number of ones, consider the one with a smaller index.
 * If no 1 exists in the matrix, return -1.
 */
public class Question1 {
    // Brute-force solution
    public int rowWithMaximum1s(int[][] mat) {
        int countMax = 0, index = -1;
        int n = mat.length, m = mat[0].length;
        for(int i = 0; i < n; i++) {
            int count1s = 0;
            for(int j = 0; j < m; j++) {
                if(mat[i][j] == 1) {
                    count1s++;
                }
                if(count1s > countMax) {
                    countMax = count1s;
                    index = i;
                } else if(count1s == countMax && i < index) {
                    index = i;
                }
            }
        }
        return index;
    }
    // Time Complexity: O(n * m)
    // Space Complexity: O(1)

    // Optimal Solution - binary search
    public int rowWithMax1s(int[][] mat) {
        int countMax = 0, index = -1;
        int n = mat.length, m = mat[0].length;
        for(int i = 0; i < n; i++) {
            int count1s = m - occurrenceOf1s(mat[i], 1);
            /* If the current count is greater than
            maximum, store the index of current row
            and update the maximum count.*/
            if(count1s > countMax) {
                countMax = count1s;
                index = i;
            }
        }
        return index;
    }

    private int occurrenceOf1s(int[] arr, int x) {
        int low = 0, high = arr.length - 1, ans = arr.length;
        while(low <= high) {
            int mid = (low + high) / 2;
            if(arr[mid] >= x) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
    // Time Complexity: O(n * log m)
    // Space Complexity: O(1)
}
