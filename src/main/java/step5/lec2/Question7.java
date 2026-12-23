package step5.lec2;

import java.util.ArrayList;

/**
 * Given an integer array nums of size n, sorted in ascending order with distinct values.
 * The array has been right rotated an unknown number of times, between 0 and n-1 (including).
 * Determine the number of rotations performed on the array.
 */
public class Question7 {
    public int findKRotation(ArrayList<Integer> nums) {
        int low = 0, high = nums.size() - 1, ans = Integer.MAX_VALUE, index = -1;

        while(low <= high) {
            int mid = low + (high - low)/2;
            // if array is sorted from start to end, return the index directly and break from the loop
            if(nums.get(low) <= nums.get(high)) {
                // ans = Math.min(ans, nums.get(low));
                // index = low; // this is wrong as even if we do not find smaller value, index gets changed
                if(nums.get(low) < ans) {
                    ans = nums.get(low);
                    index = low;
                }
                break;
            }
            // left half sorted, take min and move left pointer
            if(nums.get(low) <= nums.get(mid)) {
                if(nums.get(low) < ans) {
                    ans = nums.get(low);
                    index = low;
                }
                low = mid + 1;
            } else { // right half sorted, take min and move right pointer
                if(nums.get(mid) < ans) {
                    ans = nums.get(mid);
                    index = mid;
                }
                high = mid - 1;
            }
        }

        return index;
    }
    // Time Complexity: O(log2 N)
    // Space Complexity: O(1)
}
