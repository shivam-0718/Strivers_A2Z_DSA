package step7.lec1;

/**
 * Count Good Numbers
 *
 * A digit string of length n is good if:
 *   - every even index (0, 2, 4, ...) holds an even digit  → {0, 2, 4, 6, 8} = 5 choices
 *   - every odd index  (1, 3, 5, ...) holds a prime digit  → {2, 3, 5, 7}    = 4 choices
 * Return the number of good strings, modulo 1e9 + 7.
 *
 * Idea: positions are independent, so multiply the choices.
 *   answer = 5^(even positions) × 4^(odd positions)  (mod 1e9 + 7)
 *   even positions = (n + 1) / 2   (ceil n/2)
 *   odd positions  = n / 2         (floor n/2)
 * n can be up to 1e15, so use fast power (same as Pow(x, n)).
 *
 * Example: n = 4 → 5^2 × 4^2 = 25 × 16 = 400
 *
 * Time: O(log n) · Space: O(1)
 */
public class Question4 {
    private static final long MOD = 1_000_000_007L;

    public int countGoodNumbers(long n) {
        long evenPositions = (n + 1) / 2;
        long oddPositions = n / 2;

        long result = (modPow(5, evenPositions) * modPow(4, oddPositions)) % MOD;
        return (int) result;
    }

    /**
     * Fast power: (base^exp) % MOD in O(log exp).
     *   exp odd  → take one base into the result
     *   always   → square the base, halve the exp
     * Take % MOD after every multiply so the long never overflows.
     */
    private long modPow(long base, long exp) {
        long result = 1;
        base %= MOD;

        while (exp > 0) {
            if (exp % 2 == 1) {
                result = (result * base) % MOD;
            }
            base = (base * base) % MOD;
            exp /= 2;
        }
        return result;
    }
}
