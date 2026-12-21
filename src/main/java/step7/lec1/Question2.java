package step7.lec1;

import java.util.ArrayList;
import java.util.List;

/**
 * Given an integer n.Generate all possible combinations of well-formed parentheses of length 2 x N.
 */
public class Question2 {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        /**
         * Generates all combinations of n pairs of balanced parentheses.
         *
         * @param n The number of pairs of parentheses.
         * @return A list containing all valid combinations of parentheses.
         */
        backtrack(0, 0, n, "", result);
        return result;
    }

    private void backtrack(int open, int close, int n, String current, List<String> result) {
        /**
         * A recursive helper function to generate all combinations
         * of balanced parentheses.
         *
         * @param open The number of open parentheses used so far.
         * @param close The number of close parentheses used so far.
         * @param n The total number of pairs of parentheses.
         * @param current The current string being built.
         * @param result The list storing all valid combinations.
         */
        // Base case: if the number of open and close parentheses used
        // is equal to the total number of pairs, add the string to the result.
        if(open == close && open + close == 2*n) {
            result.add(current);
            return;
        }

        // If the number of open parentheses used is less than the total
        // number of pairs, add an open parenthesis and call the function recursively.
        if(open < n) {
            backtrack(open + 1, close, n, current + "(", result);
        }

        // If the number of close parentheses used is less than the number
        // of open parentheses, add a close parenthesis and call the function recursively.
        if(close < open) {
            backtrack(open, close + 1, n, current + ")", result);
        }
    }
    // Time Complexity: O(2^2N)
    // Space Complexity: O(N * 2^2N)
}
