package step6.lec3;

/**
 * <h2>Sum of Beauty of All Substrings</h2>
 * <p><b>Step 6 · Lecture 3 — Substring Problems</b></p>
 *
 * <p>The <b>beauty</b> of a string = (frequency of the most frequent character) −
 * (frequency of the least frequent character), counting only characters that appear.
 * Given a string {@code s}, return the sum of the beauty of <b>all</b> its substrings.</p>
 *
 * <h3>Idea — fix the start, grow the end, reuse the frequency array</h3>
 * <ol>
 *   <li>Fix a start index {@code i} and create a fresh {@code freq[26]}.</li>
 *   <li>Move the end index {@code j} from {@code i} to {@code n − 1}. Each step adds one character,
 *       so only {@code freq[s[j]]} changes — no need to recount the whole substring.</li>
 *   <li>Scan the 26 counts: max over all, min over <b>non-zero</b> counts only
 *       (a letter that never appears is not "least frequent").</li>
 *   <li>Add {@code max − min} to the total.</li>
 * </ol>
 *
 * <h3>Example</h3>
 * <pre>
 *   s = "aabcb" → 5
 *   Substrings with non-zero beauty:
 *     "aab"   a:2 b:1        → 2 − 1 = 1
 *     "aabc"  a:2 b:1 c:1    → 2 − 1 = 1
 *     "aabcb" a:2 b:2 c:1    → 2 − 1 = 1
 *     "abcb"  a:1 b:2 c:1    → 2 − 1 = 1
 *     "bcb"   b:2 c:1        → 2 − 1 = 1
 *   Total = 5
 * </pre>
 *
 * <p><b>Time:</b> O(n² × 26) ≈ O(n²) — n² substrings, a 26-letter scan for each.
 * <b>Space:</b> O(26) = O(1).</p>
 */
public class Question3 {

    public int beautySum(String s) {
        int totalBeauty = 0;

        for (int i = 0; i < s.length(); i++) {
            int[] freq = new int[26]; // fresh counts for every new start

            for (int j = i; j < s.length(); j++) {
                // Substring s[i..j] = previous substring + one new character
                freq[s.charAt(j) - 'a']++;

                // Max and min over letters that actually appear
                int maxFreq = Integer.MIN_VALUE, minFreq = Integer.MAX_VALUE;
                for (int f : freq) {
                    if (f > 0) {
                        maxFreq = Math.max(maxFreq, f);
                        minFreq = Math.min(minFreq, f);
                    }
                }

                totalBeauty += maxFreq - minFreq;
            }
        }

        return totalBeauty;
    }
}