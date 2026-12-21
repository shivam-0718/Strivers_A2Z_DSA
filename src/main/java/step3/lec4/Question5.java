package step3.lec4;

/**
 * Given an integer array nums. Find the subarray with the largest product, and return the product of the elements present in that subarray.
 * A subarray is a contiguous non-empty sequence of elements within an array.
 */

public class Question5 {
    // brute-force solution
    public static int maxProductSubarray(int[] nums) {
        int n = nums.length;
        int maxProduct = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++) {
            for(int j = i; j < n; j++) {
                long product = 1;
                for(int k = i; k <= j; k++) {
                    product *= (long)nums[k];
                    maxProduct = Math.max(maxProduct, (int)product);
                }
            }
        }
        return maxProduct;
    }
    // Time Complexity: ~O(N^3)
    // Space Complexity: O(1)

    // better solution
    public static int maxProductSubArray(int[] nums) {
        int n = nums.length;
        int maxProduct = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++) {
            long product = 1;
            for(int j = i; j < n; j++) {
                product *= (long)nums[j];
                maxProduct = Math.max(maxProduct, (int)product);
            }
        }
        return maxProduct;
    }
    // Time Complexity: ~O(N^2)
    // Space Complexity: O(1)

    // optimal solution - modified Kadane's algorithm
    public static int maxProduct(int[] nums) {
        int maxProduct = Integer.MIN_VALUE;
        long prefix = 1, suffix = 1;
        for(int i = 0; i < nums.length; i++) {
            if(prefix == 0) {
                prefix = 1L;
            }
            if(suffix == 0) {
                suffix = 1L;
            }
            prefix *= (long)nums[i];
            suffix *= (long)nums[nums.length - 1 - i];
            maxProduct = Math.max(maxProduct, Math.max((int)prefix, (int)suffix));
        }

        return maxProduct;
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)
}
