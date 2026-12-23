package step5.lec2;

import java.util.ArrayList;

/**
 * Given an integer array nums of size N, sorted in ascending order with distinct values, and then rotated an unknown
 * number of times (between 1 and N), find the minimum element in the array.
 */
public class Question6 {
    public int findMin(ArrayList<Integer> arr) {
        int low = 0, high = arr.size() - 1, ans = Integer.MAX_VALUE;

        while(low <= high) {
            int mid = low + (high - low)/2;
            if(arr.get(low) <= arr.get(mid) && arr.get(mid) <= arr.get(high)) { // array is sorted with 0 rotation
                ans = Math.min(ans, arr.get(low));
                break;
            }
            if(arr.get(low) <= arr.get(mid)){
                ans = Math.min(ans, arr.get(low));
                low = mid + 1;
            } else {
                ans = Math.min(ans, arr.get(mid));
                high = mid - 1;
            }
        }
        return ans;
    }
    // Time Complexity: O(log2 N)
    // Space Complexity: O(1)
}
