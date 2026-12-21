package step3.lec4;

/**
 * Given an integer array nums of size n containing values from [1, n] and each value appears exactly once in the array,
 * except for A, which appears twice and B which is missing.
 * <p>
 * Return the values A and B, as an array of size 2, where A appears in the 0-th index and B in the 1st index.
 * Note: You are not allowed to modify the original array.
 * </p>
 */
public class Question2 {
    // brute-force solution
    public static int[] findMissingAndRepeatingNumber(int[] nums) {
        int x = -1, y = -1; // x = repeated number, y = missing number
        int n = nums.length;
        for(int i = 1; i <= n; i++) {
            int count = 0;
            for(int j = 0; j < n; j++) {
                if(nums[j] == i) {
                    count++;
                }
            }
            if(count == 2) {
                x = i;
            } else if(count == 0) {
                y = i;
            }
            if(x != -1 && y != -1) {
                break;
            }
        }
        return new int[]{x, y};
    }
    // Time Complexity: O(N^2)
    // Space Complexity: O(1)

    // better solution
    public static int[] findMissingAndRepeatingNumbers(int[] nums) {
        int x = -1, y = -1, n = nums.length;
        int[] hashArray = new int[n + 1];

        // pre-computation
        for(int i = 0; i < n; i++) {
            hashArray[nums[i]]++;
        }

        for(int i = 1; i < hashArray.length; i++) {
            if(hashArray[i] == 2) {
                x = i;
            } else if(hashArray[i] == 0) {
                y = i;
            }
            if(x != -1 && y != -1) {
                break;
            }
        }

        return new int[]{x, y};
    }
    // Time Complexity: O(2N)(one to store the frequency in an array, and other to traverse through the array)
    // Space Complexity: O(N + 1)

    // optimal solution - addition
    public static int[] findMissingRepeatingNumbers(int[] nums) {
        // Try this logic by hand first, then implement it
        long n = nums.length;
        // s - sn
        // s2 - s2n
        long sn = (long)(n * (n + 1)) / 2; // sum of n natural numbers
        long s2n = (long)(n * (n + 1) * (2*n + 1))/6; // sum of squares of n natural numbers
        long s = 0, s2 = 0;

        for(int i = 0; i < n; i++) {
            s += (long)nums[i];
            s2 += (long)Math.pow(nums[i], 2);
        }

        long val1 = s - sn; // x - y
        long val2 = s2 - s2n; // S2 - S2n = X^2 - Y^2
        val2 = val2 / val1;

        long x = (val1 + val2) / 2; // Calculate X + Y using X + Y = (X^2 - Y^2) / (X - Y)
        long y = (x - val1);

        return new int[]{(int) x, (int) y};
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)
}
