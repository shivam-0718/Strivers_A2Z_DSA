package step6.lec3;

/**
 * <h2>Longest Palindromic Substring</h2>
 * <p><b>Step 6 · Lecture 3 — Substring Problems</b></p>
 *
 * <p>Given a string {@code s}, return the longest palindromic substring in {@code s}.
 * A palindromic substring is a contiguous part of the string that reads the same
 * forwards and backwards.</p>
 *
 * <h3>Idea — expand around every centre</h3>
 * <p>Every palindrome is symmetric around a centre:</p>
 * <ul>
 *   <li><b>Odd length</b> ("aba"): the centre is one character → start with left = right = i.</li>
 *   <li><b>Even length</b> ("abba"): the centre is the gap between two characters →
 *       start with left = i, right = i + 1.</li>
 * </ul>
 * <p>From each of the 2n − 1 centres, move left and right outward while the characters match.
 * Keep the widest window seen. No need to check all O(n²) substrings one by one.</p>
 *
 * <h3>Example</h3>
 * <pre>
 *   s = "babad"  →  "bab"  ("aba" is also valid)
 *   s = "cbbd"   →  "bb"   (even centre between the two b's)
 *
 *   Centre i = 1 ('a') in "babad":
 *     left = 1, right = 1 → 'a' == 'a' → expand
 *     left = 0, right = 2 → 'b' == 'b' → expand
 *     left = −1           → stop → palindrome is [0 .. 2] = "bab"
 * </pre>
 *
 * <p><b>Time:</b> O(n²) — n centres × up to n expansion. <b>Space:</b> O(1).</p>
 */
public class Question2 {
    public String longestPalindrome(String s) {
        int n = s.length();
        if (n == 0) return "";

        // Best palindrome found so far, as inclusive indices [start ... end]
        int start = 0, end = 0;

        for (int i = 0; i < n; i++) {
            // Odd-length palindrome: centre is the character at i  (e.g. "aba")
            int[] odd = expandFromCenter(s, i, i);
            // Even-length palindrome: centre is the gap between i and i + 1  (e.g. "abba")
            int[] even = expandFromCenter(s, i, i + 1);

            // Keep the wider one. (end − start) compares widths; +1 is the same on both sides, so it is skipped
            if (odd[1] - odd[0] > end - start) {
                start = odd[0];
                end = odd[1];
            }
            if (even[1] - even[0] > end - start) {
                start = even[0];
                end = even[1];
            }
        }

        // substring's end index is exclusive, hence end + 1
        return s.substring(start, end + 1);
    }

    /**
     * Expands outward from (left, right) while the characters match and the indices are in range.
     *
     * <p><b>Why left + 1 and right − 1?</b> The loop stops one step <b>too far</b> — either an index
     * went out of range or s[left] != s[right]. The last valid palindrome is one step inward on both
     * sides, so it is [left + 1 .. right − 1].</p>
     *
     * <p>For an even centre with no match at the start (e.g. "ab", left = 0, right = 1), the loop never
     * runs and this returns [1 .. 0] — an empty window (end − start = −1), so it never wins.</p>
     *
     * @return {start, end} of the palindrome, both inclusive
     */
    private int[] expandFromCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return new int[]{left + 1, right - 1};
    }
}