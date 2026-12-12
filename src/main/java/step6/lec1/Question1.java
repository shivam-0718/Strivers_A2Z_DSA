package step6.lec1;

/**
 * Remove Outermost Parentheses (LeetCode 1021).
 *
 * <p>You get a valid parentheses string {@code s}. Split it into its smallest
 * balanced blocks (each block opens and closes completely, e.g. {@code "(()())"}
 * and {@code "(())"}). From every block, delete its first {@code '('} and its
 * last {@code ')'}. Return what is left.
 *
 * <pre>
 * Example: s = "(()())(())"
 * Blocks:  "(()())" + "(())"
 * Strip:   "()()"   + "()"
 * Output:  "()()()"
 * </pre>
 */
public class Question1 {
    /**
     * Removes the outermost pair of parentheses from every balanced block.
     *
     * <p>Approach: track the depth (balance). A {@code '('} at depth 0 opens a
     * new block, and the {@code ')'} that brings the depth back to 0 closes it.
     * Those two are the outermost pair, so skip them and keep everything else.
     *
     * <p>Order matters: for {@code '('} check the depth and then increase it;
     * for {@code ')'} decrease it and then check. Both outermost brackets are
     * then seen at depth 0 and skipped.
     *
     * <p>Time: O(n) · Space: O(n) for the result
     *
     * @param s a valid parentheses string
     * @return {@code s} with the outermost parentheses of every block removed
     */
    public static String removeOuterParentheses(String s) {
        StringBuilder res = new StringBuilder();
        int balance = 0; // current depth: open '(' not yet closed

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                // balance > 0 → we're already inside a block, so this '(' is inner: keep it
                // balance == 0 → this '(' starts a new block: skip it (outermost)
                if (balance > 0) {
                    res.append(s.charAt(i));
                }
                balance++;
            } else {
                // close first, then check depth
                balance--;
                // balance > 0 → still inside the block, so this ')' is inner: keep it
                // balance == 0 → this ')' ends the block: skip it (outermost)
                if (balance > 0) {
                    res.append(s.charAt(i));
                }
            }
        }
        return res.toString();
    }
}
