package step5.lec3;

/**
 * Given two numbers N and M, find the Nth root of M. The Nth root of a number M is defined as a number X such that
 * when X is raised to the power of N, it equals M. If the Nth root is not an integer, return -1.
 */
public class Question2 {
    // brute-force solution
    public int NthRootOfNumber(int N, int M) {
        int ans = -1, product = 1;
        for(int i = 1; i <= N; i++) {
            product = (int)Math.pow(i, N);
            if(product == M) {
                ans = i;
            } else if (product > M) {
                break;
            }
        }
        return ans;
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)

    // optimal solution
    public int NthRoot(int N, int M) {
        int low = 1, high = M, ans = -1;
        while(low <= high) {
            int mid = low + (high - low)/2;
            int product = (int)Math.pow(mid, N);
            if(product == M) {
                ans = mid;
                break;
            } else if(product < M) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
    // Time Complexity: O(log2 N)
    // Space Complexity: O(1)
}
