package step5.lec2;

/**
 * Given an integer array nums, sorted in ascending order (with distinct values) and a target value k.
 * The array is rotated at some pivot point that is unknown.
 * Find the index at which k is present and if k is not present return -1.
 */
public class Question4 {
    // brute-force solution
    public int searchInRotatedSortedArray(int[] nums, int k) {
        int index = -1;
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == k) {
                index = i;
                break;
            }
        }
        return index;
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)

    // optimal solution
    public int search(int[] nums, int k) {
        int index = -1, low = 0, high = nums.length - 1;
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(nums[mid] == k) {
                index = mid;
                return index;
            }

            // check the sorted portion - whether it is left-half or right-half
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
        return index;
    }
    // Time Complexity: O(log2 N)
    // Space Complexity: O(1)
}
