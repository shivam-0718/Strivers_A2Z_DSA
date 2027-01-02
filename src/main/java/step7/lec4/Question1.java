package step7.lec4;
import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Letter Combinations of a Phone Number</h2>
 * <p><b>Step 7 · Lecture 4: Recursion</b> · LeetCode 17</p>
 *
 * <p>Given a string of digits from 2 to 9, return all letter combinations the
 * number can represent on a phone keypad. Any order is allowed.</p>
 *
 * <h3>Example</h3>
 * <pre>
 *   digits = "34"      3 → "def", 4 → "ghi"
 *
 *                    ""
 *          /         |         \
 *         d          e          f        (index 0, digit 3)
 *       / | \      / | \      / | \
 *     dg dh di   eg eh ei   fg fh fi     (index 1, digit 4)
 *
 *   Output: [dg, dh, di, eg, eh, ei, fg, fh, fi]
 * </pre>
 *
 * <h3>Intuition</h3>
 * <p>Build each word one letter at a time. Start with an empty word, choose one
 * letter for the current digit, and move to the next digit. When no digits are
 * left, the word is complete.</p>
 *
 * <h3>Approach</h3>
 * <ol>
 *   <li>Store the keypad in an array, where the index is the digit. 0 and 1 are empty.</li>
 *   <li><b>Edge case:</b> empty input → return an empty list, not [""].</li>
 *   <li><b>Base case:</b> index == digits.length() → add the current word.</li>
 *   <li><b>Recursive case:</b> loop over the current digit's letters and call the
 *       helper with index + 1 and current + letter.</li>
 * </ol>
 *
 * <h3>Notes</h3>
 * <ul>
 *   <li><b>Not a pick / skip question:</b> every digit must give exactly one letter, so the
 *       branches come from a loop (3 or 4 per digit).</li>
 *   <li><b>No explicit backtracking:</b> current + letter creates a new String, so the
 *       caller's {@code current} never changes. With a StringBuilder, the last
 *       character must be removed after each call.</li>
 * </ul>
 *
 * <p><b>Time:</b> O(4<sup>n</sup> × n): up to 4 letters per digit, and each word has
 * length n. <b>Space:</b> O(n) recursion depth, excluding the strings and result list.</p>
 */
public class Question1 {
    private final String[] map = new String[]{"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"}; // index = digit, value = its letters

    public List<String> letterCombinations(String digits) {
        List<String> results = new ArrayList<>();
        if(digits.isEmpty()) {
            return results;
        }
        helper(digits, results, 0, "");
        return results;
    }

    private void helper(String digits, List<String> results, int index, String current) {
        // Base case: every digit in digits string has been used, so the word is complete
        if(index == digits.length()) {
            results.add(current);
            return;
        }

        // char → int: subtracting '0' takes the difference of the ASCII codes ('3' - '0' = 51 - 48 = 3),
        // which gives the array index to get the letters for the current digit
        String letters = map[digits.charAt(index) - '0'];

        for(int i = 0; i < letters.length(); i++) {
            helper(digits, results, index + 1, current + letters.charAt(i));
        }
    }
}
