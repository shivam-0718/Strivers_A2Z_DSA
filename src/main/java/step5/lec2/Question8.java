package step5.lec2;

/**
 * Given an array nums sorted in non-decreasing order. Every number in the array except one appears twice.
 * Find the single number in the array.
 */
public class Question8 {
    // brute-force solution
    public int singleUniqueElement(int[] nums) {
        if(nums.length == 1) {
            return nums[0];
        }

        int ans = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++) {
            if(i == 0) {
                if(nums[i] != nums[i + 1]) {
                    return nums[0];
                }
            } else if (i == nums.length - 1) {
                if(nums[i] != nums[i - 1]) {
                    return nums[nums.length - 1];
                }
            } else if(nums[i] != nums[i - 1] && nums[i + 1] != nums[i]) {
                return nums[i];
            }
        }
        return ans;
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)

    // optimal solution
    public int singleNonDuplicate(int[] nums) {
        if(nums.length == 1) {
            return nums[0];
        }
        if(nums[0] != nums[1]) {
            return nums[0];
        }
        if(nums[nums.length - 1] != nums[nums.length - 2]) {
            return nums[nums.length - 1];
        }

        int low = 1, high = nums.length - 2;
        while(low <= high) {
            int mid = low + (high - low) / 2;

            // founding the single element -> if nearby elements are not equal to nums[mid]
            // then return the answer
            if(nums[mid] != nums[mid - 1] && nums[mid] != nums[mid + 1]) {
                return nums[mid];
            }

            // eliminating left half and right half
            // (even, odd) -> left half
            // (odd, even) -> right half
            // (even, odd), if below condition valid, that means single element is at right half, eliminate left half
            if((mid % 2 == 1 && nums[mid] == nums[mid - 1]) || (mid % 2 == 0 && nums[mid] == nums[mid + 1])) {
                low = mid + 1;
            } else {
                high = mid - 1; // eliminate right half if above condition is false
            }
        }
        return -1;
    }
    // Time Complexity: O(log2 N)
    // Space Complexity: O(1)
}
