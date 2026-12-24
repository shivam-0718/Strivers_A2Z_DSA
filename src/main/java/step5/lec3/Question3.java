package step5.lec3;

/**
 * Given an array of integers nums and an integer limit as the threshold value, find the smallest positive integer divisor
 * such that upon dividing all the elements of the array by this divisor, the sum of the division results is less than
 * or equal to the threshold value.
 * After dividing each element by the chosen divisor, take the ceiling of the result (i.e., round up to the next whole number).
 */
public class Question3 {
    // brute-force solution
    public int smallestDivisorInArray(int[] nums, int limit) {
        for(int i = 1; i <= max(nums); i++) {
            int sum = 0;
            for(int j = 0; j < nums.length; j++) {
                sum += Math.ceil((double) nums[j] / (double) i);
            }
            if(sum <= limit) {
                return i;
            }
        }
        return -1; // dummy return
    }

    private int max(int[] nums) {
        int maxValue = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++) {
            maxValue = Math.max(maxValue, nums[i]);
        }
        return maxValue;
    }
    // Time Complexity: O(N^max(array))
    // Space Complexity: O(1)

    // optimal solution - binary search
    public int smallestDivisor(int[] nums, int limit) {
        int low = 1, high = max(nums), sum = 0, ans = 1;
        while(low <= high) {
            int mid = low + (high - low) / 2;
            sum = sumOfArrayElements(nums, mid);
            if(sum > limit) {
                low = mid + 1;
            } else {
                ans = mid;
                high = mid - 1;
            }
        }
        return ans;
    }

    private int sumOfArrayElements(int[] nums, int divisor) {
        int sum = 0;
        for(int i = 0; i < nums.length; i++) {
            sum += (int)Math.ceil((double) nums[i] / (double) divisor);
        }
        return sum;
    }
    // Time Complexity: O(log(max)*N)
    // Space Complexity: O(1)
}
