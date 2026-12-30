package step7.lec3;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Subsets I — Subset Sums</h2>
 * <p><b>Step 7 · Lecture 3 — Recursion</b> · Pre-requisite: Power Set</p>
 *
 * <p>Given an array {@code nums} of {@code n} integers, return the sums of <b>all</b> its subsets
 * (2<sup>n</sup> of them, including the empty subset with sum 0). Output can be in any order.</p>
 *
 * <h3>Idea — pick / not pick, but carry only the sum</h3>
 * <ul>
 *   <li>Same tree as Power Set: at each index, <b>include</b> nums[i] or <b>exclude</b> it.</li>
 *   <li>The question wants only the totals, so pass a running {@code sum} instead of a list —
 *       no add / remove (backtracking) needed.</li>
 *   <li><b>Include:</b> f(i + 1, sum + nums[i]) · <b>Exclude:</b> f(i + 1, sum).</li>
 *   <li><b>Base case:</b> i == n → every element decided → add {@code sum} to the result.</li>
 *   <li>Start with f(0, 0).</li>
 * </ul>
 *
 * <h3>Example</h3>
 * <pre>
 *   nums = [2, 3]
 *
 *                 f(0, 0)
 *        take 2 /         \ skip 2
 *         f(1, 2)          f(1, 0)
 *   take 3 /   \ skip  take 3 /  \ skip
 *     f(2,5)  f(2,2)    f(2,3)   f(2,0)
 *       5       2         3        0
 *
 *   Output: [5, 2, 3, 0]   (sort it if the platform expects sorted output)
 * </pre>
 *
 * <p><b>Time:</b> O(2<sup>n</sup>) — one leaf per subset, O(1) work each.
 * <b>Space:</b> O(n) recursion depth + O(2<sup>n</sup>) for the result list.</p>
 */
public class Question3 {
    public List<Integer> subsetSums(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        subsetSum(0, 0, nums, ans);
        return ans;
    }

    private void subsetSum(int index, int sum, int[] nums, List<Integer> ans) {
        // base case: add the sum into List
        if(index == nums.length) {
            ans.add(sum);
            return;
        }

        // take the num, add to sum and move recursively
        subsetSum(index + 1, sum + nums[index], nums, ans);

        // not take the num, and move recursively
        subsetSum(index + 1, sum, nums, ans);
    }
}
