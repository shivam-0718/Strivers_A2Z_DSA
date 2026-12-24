package step5.lec3;

/**
 * Minimum days to make M bouquets
 * Given n roses and an array nums where nums[i] denotes that the 'ith' rose will bloom on the nums[i]th day,
 * only adjacent bloomed roses can be picked to make a bouquet. Exactly k adjacent bloomed roses are required
 * to make a single bouquet. Find the minimum number of days required to make at least m bouquets,
 * each containing k roses. Return -1 if it is not possible.
 */
public class Question5 {
    public int aRoseGarden(int n, int[] nums, int k, int m) {
        // impossible case, where the total no of flowers is more than n flowers
        if(m * k > n) {
            return -1;
        }

        int minDays = minimum(nums), maxDays = maximum(nums), noOfDays = 0;

        // possible case
        for(int i = minDays; i <= maxDays; i++) {
            if(isPossible(nums, i, m, k)) {
                noOfDays = i;
                break;
            }
        }
        return noOfDays;
    }

    private boolean isPossible(int[] nums, int day, int m, int k) {
        int n = nums.length, count = 0, noOfBouquets = 0;
        for(int i = 0; i < n; i++) {
            if(nums[i] <= day) { // blooming of that flower is possible
                count++;
            } else {
                noOfBouquets += (count / k);
                count = 0;
            }
        }

        noOfBouquets += (count / k); // creating bouquet with the remaining flowers
        if(noOfBouquets >= m) {
            return true;
        }

        return false;
    }

    private int minimum(int[] nums) {
        int ans = Integer.MAX_VALUE;
        for(int i = 0; i < nums.length; i++) {
            ans = Math.min(ans, nums[i]);
        }
        return ans;
    }

    private int maximum(int[] nums) {
        int ans = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++) {
            ans = Math.max(ans, nums[i]);
        }
        return ans;
    }
    // Time Complexity: O((max-min+1) * N)
    // Space Complexity: O(1)

    // optimal solution - binary search
    public int roseGarden(int n, int[] nums, int k, int m) {
        if(m * k > n) {
            return -1;
        }
        int low = minimum(nums), high = maximum(nums);
        while(low <= high) {
            int mid = (low + high)/2;
            if(isPossible(nums, mid, m, k)) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
    // Time Complexity: O(log((max-min+1) * N))
    // Space Complexity: O(1)
}
