package step5.lec3;

/**
 * Given a sorted array of unique positive integers arr, your task is to return the kth missing positive number that is
 * not present in arr.
 * The array is guaranteed to be strictly increasing, and the missing numbers are those positive integers that do not
 * appear in arr but would appear in a full sequence starting from 1.
 */
public class Question7 {
    // brute-force solution
    public static int findKthPositiveNumber(int[] arr, int k) {
        int n = arr.length;
        for(int i = 0; i < n; i++) {
            if(arr[i] <= k) {
                k++;
            } else {
                return k;
            }
        }
        return -1;
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)

    // optimal solution - binary search
    public static int findKthPositive(int[] arr, int k) {
        int n = arr.length;
        int low = 0, high = n - 1;

        while(low <= high) {
            int mid = (low + high) / 2;
            int missing = arr[mid] - (mid + 1);
            if(missing < k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return high + 1 + k;
    }
    // Time Complexity: O(log2 N)
    // Space Complexity: O(1)
}
