package step3.lec3;

/**
 * Given an integer array nums, find the subarray with the largest sum and return the sum of the elements present in that subarray.
 * A subarray is a contiguous non-empty sequence of elements within an array.
 */
public class Question14 {
    // brute-force solution
    public static int maximumSubArray(int[] nums) {
        //brute-force solution
        int maxSum = -10000; // this can be changed as per constraints
        int n = nums.length;
        for(int i = 0; i < n; i++) {
            for(int j = i; j < n; j++) {
                int sum = 0;
                for(int k = i; k <= j; k++) {
                    sum += nums[k];
                }
                maxSum = Math.max(sum, maxSum);
            }
        }
        return maxSum;
    }
    // Time Complexity: ~ O(N^3)
    // Space Complexity: O(1)

    // better solution
    public static int maxSubArraySum(int[] nums) {
        // better solution
        int maxSum = -10000;
        int n = nums.length;
        for(int i = 0; i < n; i++) {
            int sum = 0;
            for(int j = i; j < n; j++) {
                sum += nums[j];
                maxSum = Math.max(sum, maxSum);
            }
        }
        return maxSum;
    }
    // Time Complexity: ~ O(N^2)
    // Space Complexity: O(1)

    // optimal solution - Kadane's algorithm
    public static int maxSubArray(int[] nums) {
        // optimal solution
        int sum = 0,  maxSum = -10000; // this number varies as per the constraints
        for(int i = 0; i < nums.length; i++) {
            sum += nums[i];
            maxSum = Math.max(sum, maxSum);
            if(sum < 0) {
                sum = 0;
            }
        }
        return maxSum;
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)
}
