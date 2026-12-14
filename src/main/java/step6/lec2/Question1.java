package step6.lec2;

import java.util.HashMap;
import java.util.Map;

/**
 * Roman to Integer.
 *
 * <p>Convert a Roman numeral to an integer. Symbols:
 * I = 1, V = 5, X = 10, L = 50, C = 100, D = 500, M = 1000.
 * Numerals are written largest to smallest; a smaller symbol placed
 * before a larger one is subtracted (IV = 4, IX = 9, XL = 40, XC = 90,
 * CD = 400, CM = 900).
 *
 * <pre>
 * Example: s = "MCMXCIV"
 * M = 1000, CM = 900, XC = 90, IV = 4
 * Output: 1994
 * </pre>
 */
public class Question1 {

    /**
     * Returns the integer value of a Roman numeral.
     *
     * <p>Approach: scan left to right. If the current symbol is smaller than
     * the next one, it is a subtractive pair, so subtract it; otherwise add it.
     * The last symbol is always added.
     *
     * <p>Time: O(n) · Space: O(1) (the map holds 7 entries)
     *
     * @param s a valid Roman numeral
     * @return its integer value
     */
    public int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int total = 0;

        for (int i = 0; i < s.length(); i++) {
            if (i + 1 < s.length() && map.get(s.charAt(i)) < map.get(s.charAt(i + 1))) {
                total -= map.get(s.charAt(i));
            } else {
                total += map.get(s.charAt(i));
            }
        }

        return total;
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)
}
