package step5.lec4;

import java.util.Arrays;

/**
 * Aggressive Cows
 * Given an array nums of size n, which denotes the positions of stalls, and an integer k, which denotes the number of aggressive cows.
 * Assign stalls to k cows such that the minimum distance between any two cows is the maximum possible. Find the maximum possible minimum distance.
 */
public class Question1 {
    // brute-force solution
    public int theAggressiveCows(int[] nums, int k) {
        Arrays.sort(nums); // sort the array
        int limit = nums[nums.length - 1] - nums[0];
        for(int i = 1; i <= limit; i++) {
            if(!canWePlace(nums, i, k)) { // checking the condition if at given distance, k cows can be placed or not
                return i - 1; // return the max of min distance b/w 2 cows
            }
        }
        return limit;
    }

    // Helper function to check whether we can place k cows at min distance apart
    private boolean canWePlace(int[] nums, int distance, int noOfCows) {
        int countCows = 1, last = nums[0];
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] - last >= distance) { // if min distance between nums[i] and nums[0] satisfies, that means i can place another cow at i
                countCows++; // place next cow
                last = nums[i]; // update last location
            }
        }
        return (countCows >= noOfCows);
    }
    // Time Complexity: O(N logN) + O((max - min) * N)
    // Space Complexity: O(1)

    // optimal solution - binary search
    public int aggressiveCows(int[] nums, int k) {
        Arrays.sort(nums);
        int low = 1, high = nums[nums.length - 1] - nums[0];
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(canWePlace(nums, mid, k)) {
                low = mid + 1; // maximize the min distance between 2 cows
            } else {
                high = mid - 1;
            }
        }
        return high; // opposite polarity
    }
    // Time Complexity: O(N logN) + O(log(max - min) * N)
    // Space Complexity: O(1)
}
