package step5.lec3;

/**
 * Given a positive integer n. Find and return its square root. If n is not a perfect square, then return the floor value of sqrt(n).
 * Use binary search to find out the square root of n
 */
public class Question1 {
    public int floorSqrt(int n) {
        long ans = 0, low = 1, high = n;
        while(low <= high) {
            long mid = (low + high) /2;
            if(mid * mid > (long)n) {
                high = mid - 1;
            } else {
                ans = mid;
                low = mid + 1;
            }
        }
        return (int)ans;
    }
    // Time Complexity: O(log2 N)
    // Space Complexity: O(1)
}
