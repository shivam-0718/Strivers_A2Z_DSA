package step5.lec3;

/**
 * Painter's partition
 * You are given A painters and an array C of N integers where C[i] denotes the length of the ith board.
 * Each painter takes B units of time to paint 1 unit of board. You must assign boards to painters such that:
 * - Each painter paints only contiguous segments of boards.
 * - No board can be split between painters.
 * - The goal is to minimize the time to paint all boards.
 * Return the minimum time required to paint all boards modulo 10000003.
 */
public class Question8 {
    // brute-force solution
    public int paintTheBoards(int A, int B, int[] C) {
        final int MOD = 10000003;
        int ans = 0;
        int low = max(C), high = sum(C);
        for(int i = low; i <= high; i++) {
            int noOfPainters = noOfPainters(C, i);
            if(noOfPainters == A) {
                ans = i;
                break;
            }
        }
        return (ans * B) % MOD;
    }

    private int max(int[] arr) {
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++) {
            max = Math.max(max, arr[i]);
        }
        return max;
    }

    private int sum(int[] arr) {
        int sum = 0;
        for(int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    private int noOfPainters(int[] time, int maxTime) {
        int painters = 1, totalTime = 0;
        for(int i = 0; i < time.length; i++) {
            if(totalTime + time[i] <= totalTime) {
                totalTime += time[i];
            } else {
                painters++;
                totalTime = time[i];
            }
        }
        return painters;
    }
    // Time Complexity: O(N * sum(C))
    // Space Complexity: O(1)

    // optimal solution - binary search
    public int paint(int A, int B, int[] C) {
        long low = (max(C)), high = sum(C), ans = high;
        long mod = 10000003;
        while(low <= high) {
            long mid = (long)(low + high) / 2L;
            if(canPaint(C, A, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return (int)((ans * B) % mod);
    }

    private boolean canPaint(int[] C, int A, long maxLen) {
        long total = 0;
        int painters = 1;
        for(int len : C) {
            if(total + len > maxLen) {
                painters++;
                total = len;
                if(painters > A) {
                    return false;
                }
            } else {
                total += len;
            }
        }
        return true;
    }
    // Time Complexity: O(N * log(sum(C)))
    // Space Complexity: O(1)
}
