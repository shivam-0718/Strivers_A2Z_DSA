package step7.lec3;

import java.util.*;

/**
 * <h2>Combination Sum II</h2>
 * <p><b>Step 7 · Lecture 3 — Recursion (combinations)</b></p>
 *
 * <p>Given a collection of candidate numbers {@code candidates} (may contain duplicates) and a
 * {@code target}, find all <b>unique</b> combinations whose numbers add up to {@code target}.
 * Each number may be used <b>only once</b> in a combination. Return the answer in sorted order.</p>
 * <p>[1, 1, 2] and [1, 2, 1] are the same combination, so only one of them is kept.</p>
 *
 * <h3>Idea — pick / not pick, and skip duplicates on the not-pick branch</h3>
 * <ol>
 *   <li><b>Sort</b> the array, so equal values sit next to each other.</li>
 *   <li><b>Pick</b> nums[i]: add it, recurse on <b>i + 1</b> (each number used once) with
 *       target − nums[i], then remove it (backtrack).</li>
 *   <li><b>Not pick:</b> don't move to i + 1 — jump to the first index with a
 *       <b>bigger</b> value (upper bound of nums[i]). If we only moved to i + 1, a skipped value
 *       could be picked again from its next copy, giving the same combination twice.</li>
 *   <li><b>Base cases:</b> target == 0 → add a copy of the list ·
 *       target &lt; 0 or i == n → stop (safe because all numbers are positive).</li>
 * </ol>
 *
 * <h3>Compared with Combination Sum I</h3>
 * <ul>
 *   <li>I: distinct numbers, unlimited reuse → pick stays on the <b>same</b> index.</li>
 *   <li>II: duplicates, each used once → pick moves to <b>i + 1</b>; not pick jumps past copies.</li>
 * </ul>
 *
 * <h3>Example</h3>
 * <pre>
 *   candidates = [10, 1, 2, 7, 6, 1, 5], target = 8
 *   sorted     = [1, 1, 2, 5, 6, 7, 10]
 *   answer     = [[1, 1, 6], [1, 2, 5], [1, 7], [2, 6]]
 * </pre>
 *
 * <p><b>Time:</b> O(2<sup>n</sup> × k), k = average combination length copied into the answer.
 * <b>Space:</b> O(n) recursion depth + the answer list.</p>
 */
public class Question2 {

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates); // equal values next to each other
        List<List<Integer>> ans = new ArrayList<>();
        findUniqueCombinations(candidates, 0, target, new ArrayList<>(), ans);
        return ans;
    }

    private void findUniqueCombinations(int[] nums, int index, int target,
                                        List<Integer> list, List<List<Integer>> ans) {
        // Exact sum reached → store a copy (list keeps changing)
        if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        // Overshot, or no numbers left
        if (target < 0 || index == nums.length) {
            return;
        }

        // Pick nums[index] -> move to the next index (each number used once)
        list.add(nums[index]);
        findUniqueCombinations(nums, index + 1, target - nums[index], list, ans);
        list.remove(list.size() - 1); // backtrack

        // Not pick -> skip every copy of nums[index], continue from the next bigger value
        int next = upperBound(nums, nums[index]);
        if (next != -1) {
            findUniqueCombinations(nums, next, target, list, ans);
        }
    }

    /**
     * First index whose value is strictly greater than {@code target}, or −1 if none.
     * Works because {@code nums} is sorted.
     */
    private int upperBound(int[] nums, int target) {
        int low = 0, high = nums.length - 1, ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
}