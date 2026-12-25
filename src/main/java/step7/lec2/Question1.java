package step7.lec2;

/**
 * Given an array nums and an integer k. Return true if there exist subsequences such that the sum of all elements in
 * subsequences is equal to k else false.
 */
public class Question1 {
    public boolean checkSubsequenceSum(int[] nums, int k) {
        return checkSumInSubsequence(nums, 0, k);
    }

    public boolean checkSumInSubsequence(int[] nums, int index, int sum) {
        // Base case: if the sum k is 0, a subsequence is found (sum can be 0 before processing all elements or at processing of all elements as well)
        if(sum == 0) {
            return true;
        }

        // Base case: if k is negative, or if all elements are processed no valid subsequence can be found
        if(sum < 0 || index == nums.length) {
            return false;
        }

        // path1 means that we are taking element, then k - element we do, and check sum; whereas path2 means we are not taking the element.
        boolean path1 = checkSumInSubsequence(nums, index + 1, sum - nums[index]);
        boolean path2 = checkSumInSubsequence(nums, index + 1, sum);
        return path1 || path2;
    }
}
