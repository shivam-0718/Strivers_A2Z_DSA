package step6.lec1;

/**
 * Maximum Nesting Depth of the Parentheses (LeetCode 1614).
 *
 * <p>You get a valid parentheses string {@code s} (it may also contain digits
 * and operators). Return its nesting depth: the largest number of
 * {@code '('} that are open at the same time.
 *
 * <pre>
 * Example: s = "(1+(2*3)+((8)/4))+1"
 * Depth:    1   2      2 3       → max = 3
 * Output:  3
 * </pre>
 */
public class Question2 {
    /**
     * Returns the maximum nesting depth of the parentheses in {@code s}.
     *
     * <p>Approach: track the current depth with a counter (same idea as Remove
     * Outermost Parentheses). Every {@code '('} goes one level deeper, so update
     * the max there; every {@code ')'} comes one level back up. Other characters
     * are ignored.
     *
     * <p>Striver's solution pushes each {@code '('} onto a stack and uses its
     * size as the depth. The stack only ever holds {@code '('}, so a counter
     * gives the same answer without the extra space.
     *
     * <p>Time: O(n) · Space: O(1) (stack version: O(n))
     *
     * @param s a valid parentheses string
     * @return the maximum nesting depth
     */
    public int maxDepth(String s) {
        int balance = 0;
        int maxDepth = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                balance++;
                maxDepth = Math.max(maxDepth, balance);
            } else if (c == ')') {
                if (balance > 0) {
                    balance--;
                }
            }
        }
        
        return maxDepth;
    }
}
