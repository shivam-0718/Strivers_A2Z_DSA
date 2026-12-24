package step7.lec2;

import java.util.*;

/**
 * <h2>Step 7 · Lecture 2 — Patterns of Subsequences (theory)</h2>
 *
 * <p><b>What is a subsequence?</b> Pick some elements of the array, keep their original order,
 * and gaps are allowed. For [3, 1, 2]: [3, 2] is a subsequence, [2, 3] is not (order changed).
 * A <b>subarray</b> is stricter: the elements must be next to each other.</p>
 *
 * <p><b>The one idea behind every pattern here:</b> stand at index i and ask one question —
 * <i>do I take nums[i] or not?</i> Two choices per index, n indices → 2<sup>n</sup> subsequences.
 * Recursion explores both choices; the recursion tree is a binary tree with 2<sup>n</sup> leaves.</p>
 *
 * <pre>
 *                       f(0, [])
 *               take 3 /        \ skip 3
 *              f(1,[3])          f(1,[])
 *          take 1 /   \ skip   take 1 /  \ skip
 *        f(2,[3,1])  f(2,[3])  f(2,[1])  f(2,[])
 *          ...         ...       ...       ...      (leaves = all 8 subsequences of [3,1,2])
 * </pre>
 *
 * <p><b>Before writing any of these functions, decide what the call should RETURN:</b></p>
 * <ul>
 *   <li>print every answer → <code>void</code></li>
 *   <li>find just one answer → <code>boolean</code> (true = stop searching)</li>
 *   <li>count the answers → <code>int/long</code> (left count + right count)</li>
 *   <li>best answer (longest, max sum…) → max/min of the two branches</li>
 * </ul>
 * <p>Then carry only the state you need: the running sum, the last picked index, picks left, etc.</p>
 */
public class SubsequenceTheory {

    // =====================================================================
    // Example 1: generate ALL subsequences
    // =====================================================================

    /**
     * Prints every subsequence of nums (2^n of them, including the empty one).
     */
    public static void generateAll(int[] nums) {
        generateAllSubsequences(nums, 0, new ArrayList<>());
    }

    /**
     * <b>Pick / not pick.</b>
     * <ol>
     *   <li><b>Base case:</b> i == n → every index has been decided → print the path.</li>
     *   <li><b>Pick:</b> add nums[i] to the path, go to i + 1.</li>
     *   <li><b>Backtrack:</b> remove that element, so the path is exactly as it was before the pick.</li>
     *   <li><b>Not pick:</b> go to i + 1 without nums[i].</li>
     * </ol>
     * Why remove? The same list object is shared by every call. If we don't undo the add,
     * the "not pick" branch would still see nums[i] inside the path.
     *
     * <p><b>Remove by INDEX, not by value:</b> <code>path.remove(path.size() - 1)</code>.
     * <code>path.remove(path.getLast())</code> calls remove(Object), which deletes the FIRST
     * equal value — wrong when the path has duplicates, e.g. [1, 2, 1] would become [2, 1].</p>
     *
     * <p><b>TC</b> O(n × 2^n): 2^n leaves, each printed list up to n long. <b>SC</b> O(n) recursion depth.</p>
     */
    private static void generateAllSubsequences(int[] nums, int i, List<Integer> path) {
        if (i == nums.length) {
            System.out.println(path);
            return;
        }

        // pick nums[i]
        path.add(nums[i]);
        generateAllSubsequences(nums, i + 1, path);

        // undo the pick, then try without nums[i]
        path.remove(path.size() - 1);
        generateAllSubsequences(nums, i + 1, path);
    }

    // =====================================================================
    // Example 2: print every subsequence whose sum == target
    // =====================================================================

    /**
     * Prints every subsequence whose elements add up to target.
     */
    public static void printWithSum(int[] nums, long target) {
        search(nums, 0, target, 0, new ArrayList<>());
    }

    /**
     * Same tree as Example 1, plus one extra piece of state: the running <code>sum</code>.
     * <ul>
     *   <li>Pick → sum + nums[i]. Not pick → sum stays the SAME.</li>
     *   <li><b>Check only at the base case.</b> Don't stop at the first time sum == target:
     *       with nums = [2, 0] and target 2, both [2, 0] and [2] are valid. Stopping early would miss one.</li>
     *   <li>The base case must <b>return in both cases</b> (match or no match), otherwise the code
     *       continues and reads nums[n] → ArrayIndexOutOfBoundsException.</li>
     *   <li>Pruning "if sum > target, return" is safe only when all numbers are ≥ 0.</li>
     * </ul>
     * <p><b>TC</b> O(2^n + L), L = total size of the printed answers. <b>SC</b> O(n).</p>
     */
    private static void search(int[] nums, int i, long target, long sum, List<Integer> path) {
        if (i == nums.length) {
            if (sum == target) {
                System.out.println(path);
            }
            return; // return whether or not it matched
        }

        // pick nums[i]: it is added to the sum
        path.add(nums[i]);
        search(nums, i + 1, target, sum + nums[i], path);

        // not pick: undo, and the sum does NOT change
        path.remove(path.size() - 1);
        search(nums, i + 1, target, sum, path);
    }

    // =====================================================================
    // Example 3: find just ONE subsequence with sum == target
    // =====================================================================

    /**
     * Returns true if some subsequence sums to target, and leaves the first one found in path.
     */
    public static boolean findWithSum(int[] nums, long target, List<Integer> path) {
        path.clear();
        return searchSum(nums, 0, 0, target, path);
    }

    /**
     * <b>Return a boolean so the search can stop the moment it succeeds.</b>
     * <ul>
     *   <li>Base case: return sum == target.</li>
     *   <li>If the pick branch returns true → return true immediately. Do NOT undo the pick:
     *       those elements are the answer, and every caller above returns true too.</li>
     *   <li>Otherwise undo the pick and return whatever the not-pick branch says.</li>
     * </ul>
     * Target 0 works too: the empty path is a valid answer.
     *
     * <p><b>TC</b> O(2^n) worst case (no answer), as low as O(n) if the first leaf matches. <b>SC</b> O(n).</p>
     */
    private static boolean searchSum(int[] nums, int i, long sum, long target, List<Integer> path) {
        if (i == nums.length) {
            return sum == target;
        }

        path.add(nums[i]);
        if (searchSum(nums, i + 1, sum + nums[i], target, path)) {
            return true; // keep the path, stop searching
        }

        path.remove(path.size() - 1);
        return searchSum(nums, i + 1, sum, target, path);
    }

    // =====================================================================
    // Example 4: COUNT subsequences with sum == target
    // =====================================================================

    /**
     * Returns how many subsequences sum to target. No path is needed — we only count.
     * The answer can be as large as 2^n, so use long.
     */
    public static long countWithSum(int[] nums, long target) {
        return countFrom(nums, 0, 0, target);
    }

    /**
     * <b>Counting pattern:</b> the base case returns 1 (valid) or 0 (not valid),
     * and every call returns <code>pick count + not-pick count</code>.
     * Each subsequence ends up in exactly one leaf, so nothing is counted twice.
     *
     * <p>Later in DP: memoize on (i, sum), because the same (i, sum) pair can repeat.</p>
     * <p><b>TC</b> O(2^n) · <b>SC</b> O(n).</p>
     */
    private static long countFrom(int[] nums, int i, long sum, long target) {
        if (i == nums.length) {
            return sum == target ? 1L : 0L;
        }

        long picked = countFrom(nums, i + 1, sum + nums[i], target);
        long skipped = countFrom(nums, i + 1, sum, target);
        return picked + skipped;
    }

    // =====================================================================
    // Example 5: DISTINCT subsequences (array has duplicates)
    // =====================================================================

    /**
     * Prints each distinct subsequence once, even when nums has repeated values.
     */
    public static void generateDistinctSubsequences(int[] nums) {
        generate(nums, 0, new ArrayList<>());
    }

    /**
     * <b>A different tree shape:</b> instead of pick / not pick, each call says
     * "which element comes NEXT in my subsequence?" and loops over the remaining indices.
     * <ul>
     *   <li>Every call prints its path first — every node of this tree is a valid subsequence.</li>
     *   <li>At one level, try each <b>value</b> only once (the <code>tried</code> set).
     *       Two equal values at the same level would build the same subsequences twice.</li>
     *   <li>Keep the original order (don't sort) — sorting changes which subsequences exist.</li>
     * </ul>
     * <p><b>TC</b> O(n × D) expected, D = number of distinct subsequences. <b>SC</b> O(n²) worst case (a set per level).</p>
     */
    private static void generate(int[] nums, int start, List<Integer> path) {
        System.out.println(path);
        Set<Integer> tried = new HashSet<>();

        for (int i = start; i < nums.length; i++) {
            if (!tried.add(nums[i])) {
                continue; // this value was already used at this level
            }
            path.add(nums[i]);
            generate(nums, i + 1, path);
            path.remove(path.size() - 1);
        }
    }

    // =====================================================================
    // Example 6: BEST subsequence — Longest Increasing Subsequence (LIS)
    // =====================================================================

    /**
     * Returns the length of the longest strictly increasing subsequence.
     */
    public static int longestIncreasingSubsequence(int[] nums) {
        int n = nums.length;
        int[][] memo = new int[n][n + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return lisFrom(nums, 0, -1, memo);
    }

    /**
     * <b>Optimisation pattern:</b> the call returns the BEST answer from index i onward.
     * <ul>
     *   <li>State = (i, prev): current index and the index of the last picked element (-1 = nothing picked yet).</li>
     *   <li>Not pick → prev stays the same.</li>
     *   <li>Pick → allowed only if nums[i] > nums[prev]; adds 1 and prev becomes i.</li>
     *   <li>Answer = max(pick, not pick).</li>
     *   <li>(i, prev) repeats a lot, so store results in memo. prev can be -1, so column = prev + 1.</li>
     * </ul>
     * This is the bridge to DP (Step 16): same recursion, plus a memo table.
     * <p><b>TC</b> O(n²) · <b>SC</b> O(n²).</p>
     */
    private static int lisFrom(int[] nums, int i, int prev, int[][] memo) {
        if (i == nums.length) {
            return 0;
        }

        int column = prev + 1;
        if (memo[i][column] != -1) {
            return memo[i][column];
        }

        // not pick
        int best = lisFrom(nums, i + 1, prev, memo);

        // pick, only if it keeps the subsequence increasing
        if (prev == -1 || nums[i] > nums[prev]) {
            int picked = 1 + lisFrom(nums, i + 1, i, memo);
            best = Math.max(best, picked);
        }

        memo[i][column] = best;
        return best;
    }

    public static void main(String[] args) {
        System.out.println("1) All subsequences of [3, 1, 2]:");
        generateAll(new int[]{3, 1, 2});

        System.out.println("2) Sum == 2 in [1, 2, 1, 0]:");
        printWithSum(new int[]{1, 2, 1, 0}, 2);

        List<Integer> one = new ArrayList<>();
        System.out.println("3) Any one with sum 3 in [1, 2, 1]: " + findWithSum(new int[]{1, 2, 1}, 3, one) + " " + one);

        System.out.println("4) Count with sum 2 in [1, 2, 1, 0]: " + countWithSum(new int[]{1, 2, 1, 0}, 2));

        System.out.println("5) Distinct subsequences of [1, 2, 1]:");
        generateDistinctSubsequences(new int[]{1, 2, 1});

        System.out.println("6) LIS of [10, 9, 2, 5, 3, 7, 101, 18]: " + longestIncreasingSubsequence(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
    }
}