package step7.lec3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <h2>Subsets II</h2>
 * <p><b>Step 7 · Lecture 3 — Recursion</b> · Pre-requisite: Subsets I / Power Set</p>
 *
 * <p>Given an integer array {@code nums} that may contain <b>duplicates</b>, return all possible
 * subsets (the power set). The result must not contain duplicate subsets. Any order is allowed.</p>
 *
 * <h3>Idea — pick / not pick, and skip all copies on the not-pick branch</h3>
 * <ol>
 *   <li><b>Sort</b> nums, so equal values sit next to each other.</li>
 *   <li><b>Pick</b> nums[i]: add it, recurse on i + 1, then remove it (backtrack).</li>
 *   <li><b>Not pick:</b> if you skip a value, skip <b>every copy</b> of it — jump to the first index
 *       with a different value. Otherwise the same subset is built twice
 *       (e.g. [1, 2(first)] and [1, 2(second)]).</li>
 *   <li><b>Base case:</b> i == n → add a <b>copy</b> of the current list.</li>
 * </ol>
 * <p>Same trick as Combination Sum II; the only difference is that every leaf is a valid answer
 * (no target to match).</p>
 *
 * <h3>Example</h3>
 * <pre>
 *   nums = [1, 2, 2]  (already sorted)
 *
 *   take 1 → take 2 → take 2 → [1, 2, 2]
 *                   → skip 2 → [1, 2]
 *          → skip both 2s    → [1]
 *   skip 1 → take 2 → take 2 → [2, 2]
 *                   → skip 2 → [2]
 *          → skip both 2s    → [ ]
 *
 *   Output: [[1, 2, 2], [1, 2], [1], [2, 2], [2], []]  — 6 subsets, no duplicates
 * </pre>
 *
 * <p><b>Time:</b> O(2<sup>n</sup> × n) — up to 2<sup>n</sup> subsets, each copied (length ≤ n),
 * plus O(n log n) to sort. <b>Space:</b> O(n) recursion depth + the result list.</p>
 */
public class Question4 {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Arrays.sort(nums);
        func(0, nums, list, ans);
        return ans;
    }

    private void func(int index, int[] nums, List<Integer> list, List<List<Integer>> ans) {
        // base case: add the sum into List
        if(index == nums.length) {
            ans.add(new ArrayList<>(list));
            return;
        }

        // take the num, add to sum and move recursively
        list.add(nums[index]);
        func(index + 1, nums, list, ans);
        list.remove(list.size() - 1);

        // not take the num, and move recursively
        for(int i = index + 1; i < nums.length; i++) {
            if(nums[i] != nums[index]) {
                func(i, nums, list, ans);
                return;
            }
        }

        // Ensure function successfully finishes when no more unique elements are left
        func(nums.length, nums, list, ans);
    }
}
