package step3.lec4;

import java.util.ArrayList;
import java.util.List;

/**
 * Given an integer array nums. Return the number of reverse pairs in the array.
 *<p>
 * An index pair (i, j) is called a reverse pair if:
 * - 0 <= i < j < nums.length
 * - nums[i] > 2 * nums[j]
 *
 * Pre-requisite: Merge sort
 * </p>
 */
public class Question4 {
    // brute-force solution
    public static int countTheReversePairs(int[] nums) {
        int reversePairs = 0;
        for(int i = 0; i < nums.length; i++) {
            for(int j = 0; j < nums.length; j++) {
                if(nums[i] > 2*nums[j] && i < j) {
                    reversePairs++;
                }
            }
        }
        return reversePairs;
    }
    // Time Complexity: O(N^2)
    // Space Complexity: O(1)

    // optimal solution - attempt this on pen and paper with merge sort, you will
    // understand the flow
    public static int reversePairs(int[] nums) {
        // We use merge sort to count all pairs (i < j) with nums[i] > 2*nums[j]
        return mergesort(nums, 0, nums.length - 1);
    }

    private static int mergesort(int[] nums, int low, int high) {
        int count = 0;
        if(low >= high) {
            return count;
        }

        // WHY count on ALL merge sorts?
        // Every pair i < j falls in one of 3 buckets:
        // 1. both in left half  -> counted by left mergeSort
        // 2. both in right half -> counted by right mergeSort
        // 3. i in left, j in right -> counted by countPairs (cross pairs)
        // So if we skip counting at any level, we will MISS cross pairs of that level.

        int mid = (low + high) / 2;
        count += mergesort(nums, low, mid); // count reverse pairs from left half
        count += mergesort(nums, mid + 1, high); // count reverse pairs from right half

        // WHY countPairs here?
        // This is the CROSS count: i in [low..mid], j in [mid+1..high].
        // Brute force would be O(n^2), but left and right are already sorted,
        // so we can count all cross reverse pairs in O(n).
        count += countPairs(nums, low, mid, high); // our step will come

        // WHY merge after counting?
        // merge() sorts nums[low..high] so that UPPER levels get sorted halves
        // and can do their own countPairs fast with two pointers.
        // Counting MUST be before merging, merging AFTER counting.
        merge(nums, low, mid, high);
        return count;
    }

    // count reverse pairs
    private static int countPairs(int[] nums, int low, int mid, int high) {
        int right = mid + 1, count = 0; // right-half pointer, only moves forward

        for(int i = low; i <= mid; i++) {
            // WHY this condition?
            // Reverse pair means nums[i] > 2*nums[j]. Use long to avoid overflow.
            // For fixed i, if it holds for this j, it also holds for smaller j,
            // but since right half is sorted, j only moves forward.
            while(right <= high && (long)nums[i] > 2L * nums[right]) {
                right++;
            }
            count += (right - (mid + 1)); // All elements in [mid+1 .. j-1] satisfy condition with this i
        }
        return count;
    }

    // merge step
    private static void merge(int[] nums, int low, int mid, int high) {
        // Standard merge step: just sorts the segment, no counting here.
        // Sorting is what makes future countPairs O(n) instead of O(n^2).
        int left = low, right = mid + 1, n = nums.length - 1;
        List<Integer> temp = new ArrayList<>();

        while(left <= mid && right <= high) {
            if(nums[left] <= nums[right]) {
                temp.add(nums[left]);
                left++;
            } else {
                temp.add(nums[right]);
                right++;
            }
        }

        while(left <= mid) {
            temp.add(nums[left]);
            left++;
        }

        while(right <= high) {
            temp.add(nums[right]);
            right++;
        }

        for(int i = low; i <= high; i++) {
            nums[i] = temp.get(i - low);
        }
    }
    // REMEMBER IN ONE LINE:
    // mergeSort = left pairs + right pairs + cross pairs,
    // cross pairs counted at EVERY level, otherwise pairs spanning that split are lost.

    // Time Complexity: O(2N * logN) (countPairs() scans each half with a two-pointer (so both halves are traversed once, O(N)) and merge() also takes O(N), the overall complexity is O(N logN), after dropping constant.
    // Space Complexity: O(N) (using a temp array to store elements in sorted order)
}
