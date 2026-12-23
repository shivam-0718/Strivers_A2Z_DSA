package step5.lec2;

/**
 * Given an integer array nums, sorted in ascending order (may contain duplicate values) and a target value k.
 * Now the array is rotated at some pivot point unknown to you. Return True if k is present and otherwise, return False.
 */
public class Question5 {
    public boolean searchInARotatedSortedArrayII(int[] nums, int k) {
        boolean ans = false;
        int low = 0, high = nums.length - 1;

        while(low <= high) {
            int mid = low + (high - low)/2;
            if(nums[mid] == k) {
                ans = true;
                break;
            }

            // edge case handling
            if(nums[low] == nums[mid] && nums[mid] == nums[high]) {
                low++;
                high--;
                continue;
            }

            if(nums[low] <= nums[mid]) {
                if(nums[low] <= k && k <= nums[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if(nums[mid] <= k && k <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return ans;
    }
    // Time Complexity: O(log2 N)
    // Space Complexity: O(1)
}
