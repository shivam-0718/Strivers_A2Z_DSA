package step7.lec1;

import java.util.ArrayList;
import java.util.List;

/**
 * Given an array of integers nums of unique elements. Return all possible subsets (power set) of the array.
 * Do not include the duplicates in the answer.
 */
public class Question3 {
    public List<List<Integer>> powerSet(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        backtrack(0, nums.length, nums, current, ans);
        return ans;
    }

    private void backtrack(int index, int n, int[] nums, List<Integer> current, List<List<Integer>> ans) {
        if(index == n) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // deciding not to take the element and move to other index
        backtrack(index + 1, n, nums, current, ans);

        // deciding to take the element and then move to the other index
        current.add(nums[index]);
        backtrack(index + 1, n, nums, current, ans);
        current.removeLast();
    }
    // Time Complexity: O(2^N)
    // Space Complexity: O(N * 2^N)
}
