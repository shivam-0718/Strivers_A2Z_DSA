package step6.lec2;

/**
 * <h2>String to Integer (atoi)</h2>
 *
 * <p>Implement {@code myAtoi(s)}, which converts the string {@code s} to a 32-bit
 * signed integer (similar to the C/C++ {@code atoi} function).</p>
 *
 * <h3>Steps</h3>
 * <ol>
 *   <li><b>Skip spaces:</b> ignore leading {@code ' '} until the first non-whitespace character.</li>
 *   <li><b>Sign:</b> {@code '-'} → negative, {@code '+'} → positive, neither → positive.</li>
 *   <li><b>Digits:</b> build the number; stop at the first non-digit or the end of the string.
 *       Leading zeros are ignored naturally ({@code 0 * 10 + 0 = 0}).</li>
 *   <li><b>Clamp</b> to {@code [-2147483648, 2147483647]}: below → {@code Integer.MIN_VALUE},
 *       above → {@code Integer.MAX_VALUE}.</li>
 *   <li><b>Return</b> the number.</li>
 * </ol>
 *
 * <h3>Examples</h3>
 * <pre>
 *   "42"            →  42
 *   "   -042"       → -42
 *   "1337c0d3"      →  1337          (stops at 'c')
 *   "0-1"           →  0             (stops at '-')
 *   "words and 987" →  0             (first non-space is not a digit or sign)
 *   "-91283472332"  → -2147483648    (clamped)
 * </pre>
 *
 * <h3>Approach</h3>
 * <p>One pointer {@code i} walks the string once: skip spaces → read sign → read digits.
 * The number is built in a {@code long}, and the limits are checked after every digit,
 * so the {@code long} itself never overflows (it stops at about 2.1 × 10<sup>9</sup>).</p>
 *
 */
public class Question2 {
    public int myAtoI(String input) {
        int i = 0, n = input.length();

        // Skip leading spaces
        while (i < n && input.charAt(i) == ' ') {
            i++;
        }

        // Read the sign (at most one)
        int sign = 1;
        if (i < n && input.charAt(i) == '-') {
            sign = -1;
            i++;
        } else if (i < n && input.charAt(i) == '+') {
            i++;
        }

        // Read digits until a non-digit or the end
        long result = 0;
        while (i < n && Character.isDigit(input.charAt(i))) {
            result = result * 10 + (input.charAt(i) - '0');
            i++;

            // Exit as soon as the value leaves the int range
            if (result * sign >= Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (result * sign <= Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
        }

        // Apply the sign and return
        return (int) (result * sign);
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)
}