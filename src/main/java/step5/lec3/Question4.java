package step5.lec3;

/**
 * Koko Eating Bananas
 * A monkey is given n piles of bananas, where the 'ith' pile has nums[i] bananas.
 * An integer h represents the total time in hours to eat all the bananas.
 * Each hour, the monkey chooses a non-empty pile of bananas and eats k bananas.
 * If the pile contains fewer than k bananas, the monkey eats all the bananas in that
 * pile and does not consume any more bananas in that hour.
 *
 * Determine the minimum number of bananas the monkey must eat per hour to finish all the bananas within h hours.
 */
public class Question4 {
    // brute-force solution
    public int minimumRateToEatAllBananas(int[] nums, int h) {
        int maximum = maximum(nums), time = 0;
        for(int i = 1; i <= maximum; i++) {
            time = calculateTotalHours(nums, i);
            if(time <= h) {
                return i;
            }
        }
        return maximum;
    }

    // finding max element from the given array
    private int maximum(int[] nums) {
        int maxElement = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++) {
            maxElement = Math.max(maxElement, nums[i]);
        }
        return maxElement;
    }

    private int calculateTotalHours(int[] nums, int rate) {
        int totalHours = 0;
        for(int i = 0; i < nums.length; i++) {
            totalHours += (int) Math.ceil((double)nums[i] / (double)rate); // ceil accepts double
        }
        return totalHours;
    }
    // Time Complexity: O(max(nums) * N)
    // Space Complexity: O(1)

    // optimal solution - binary search
    public int minimumRateToEatBananas(int[] nums, int h) {
        int low = 1, high = maximum(nums);
        while(low <= high) {
            int mid = low + (high - low)/2;
            int time = calculateTotalHours(nums, mid);

            if(time <= h) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low; // opposite polarity: low moved from not answer to the correct answer, and vice versa
    }
}
