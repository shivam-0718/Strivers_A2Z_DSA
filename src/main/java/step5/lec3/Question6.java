package step5.lec3;

/**
 * Capacity to ship packages within D days
 * You are given an array weights where weights[i] represents the weight of the i-th package on a conveyor belt.
 * All the packages must be shipped in the order given from one port to another within D days.
 * Each day, the ship can carry a contiguous sequence of packages, as long as the total weight does not exceed its maximum capacity.
 * Your task is to find the minimum possible capacity of the ship so that all packages can be shipped within the given number of days.
 */
public class Question6 {
    // brute-force solution
    public int shipWithinGivenDays(int[] weights, int days) {
        int capacity = 0;
        for(int i = max(weights); i <= sumOfElements(weights); i++) {
            int daysRequired = capacity(weights, i); // i is the current capacity of the ship, and with this function we will calculate number of days
            if(daysRequired <= days) {
                capacity = i;
                break;
            }
        }
        return capacity;
    }

    private int max(int[] nums) {
        int maxValue = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++) {
            maxValue = Math.max(maxValue, nums[i]);
        }
        return maxValue;
    }

    private int sumOfElements(int[] nums) {
        int sum = 0;
        for(int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        return sum;
    }

    private int capacity(int[] weights, int capacity) {
        int day = 1, load = 0;
        for(int i = 0; i < weights.length; i++) {
            if(load + weights[i] > capacity) {
                day++;
                load = weights[i];
            } else {
                load += weights[i];
            }
        }
        return day;
    }
    // Time Complexity: O(sum(weights) - max(weights) + 1 * N)
    // Space Complexity: O(1)

    // optimal solution - Binary search
    public int shipWithinDays(int[] weights, int days) {
        int capacity = 0, low = max(weights), high = sumOfElements(weights);

        while(low <= high) {
            int mid = low + (high - low)/2;
            int daysRequired = capacity(weights, mid);

            if(daysRequired <= days) {
                capacity = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return capacity;
    }
    // Time Complexity: O(log(sum(weights) - max(weights) + 1) * N)
    // Space Complexity: O(1)
}
