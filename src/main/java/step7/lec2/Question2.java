package step7.lec2;

/**
 * Given an array nums and an integer k.
 * Return the number of non-empty subsequences of nums such that the sum of all elements in the subsequence is equal to k
 */
public class Question2 {
    public int countSubsequenceWithTargetSum(int[] nums, int k) {
        return generateSubsequences(nums, 0, k);
    }

    private int generateSubsequences(int[] nums, int index, int k) {
        if(k == 0) {
            return 1;
        }

        if(k < 0 || index == nums.length) {
            return 0;
        }

        int path1 = generateSubsequences(nums, index + 1, k - nums[index]);
        int path2 = generateSubsequences(nums, index + 1, k);
        return path1 + path2;
    }
}
