package step7.lec3;

import java.util.List;
import java.util.ArrayList;

/**
 * <h2>Combination Sum I</h2>
 * <p><b>Step 7 · Lecture 3 — Recursion (combinations)</b></p>
 *
 * <p>Given an array of <b>distinct</b> integers {@code candidates} and a {@code target},
 * return all unique combinations whose numbers add up to {@code target}.
 * The <b>same number may be used any number of times</b>. Two combinations are different
 * if the count of at least one number differs. Order of the output does not matter.</p>
 *
 * <h3>Idea — pick / not pick, but stay on the same index after a pick</h3>
 * <ul>
 *   <li><b>Pick</b> candidates[i] (only if it is ≤ target): add it, recurse with the
 *       <b>same i</b> and target − candidates[i], so it can be picked again.</li>
 *   <li><b>Backtrack:</b> remove it from the list.</li>
 *   <li><b>Not pick:</b> move to i + 1 with the same target — never come back to this number.</li>
 *   <li><b>Base case:</b> i == n → if target == 0, add a <b>copy</b> of the list.</li>
 * </ul>
 * <p>Moving forward only (never back to an earlier index) is what stops duplicates like
 * [2, 3] and [3, 2].</p>
 *
 * <h3>Example</h3>
 * <pre>
 *   candidates = [2, 3, 6, 7], target = 7  →  [[2, 2, 3], [7]]
 *   candidates = [2, 3, 5],    target = 8  →  [[2, 2, 2, 2], [2, 3, 3], [3, 5]]
 * </pre>
 *
 * <p><b>Time:</b> O(2<sup>t</sup> × k) — t = target (depth when the smallest number is picked
 * repeatedly), k = average length of a combination copied into the answer.
 * <b>Space:</b> O(t) recursion depth + the answer list.</p>
 */
public class Question1 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        findCombination(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }

    private void findCombination(int index, int[] candidates, int target,
                                 List<List<Integer>> ans, List<Integer> ds) {
        // All numbers decided: keep the list only if the target was reached exactly
        if (index == candidates.length) {
            if (target == 0) {
                ans.add(new ArrayList<>(ds)); // add the ds into ans list to save the sequence
            }
            return;
        }

        // Pick: allowed only if it does not overshoot; stay on the same index (reuse allowed)
        if (candidates[index] <= target) {
            ds.add(candidates[index]);
            findCombination(index, candidates, target - candidates[index], ans, ds);
            ds.remove(ds.size() - 1); // backtrack
        }

        // Not pick: move to the next number with the same target
        findCombination(index + 1, candidates, target, ans, ds);
    }
}