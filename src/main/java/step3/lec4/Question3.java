package step3.lec4;

import java.util.ArrayList;

/**
 * Given an integer array nums. Return the number of inversions in the array.
 * Two elements a[i] and a[j] form an inversion if a[i] > a[j] and i < j.
 * <p>
 * - It indicates how close an array is to being sorted.
 * - A sorted array has an inversion count of 0.
 * - An array sorted in descending order has maximum inversion.
 *
 * Pre-requisite: Merge Sort
 * </p>
 */
public class Question3 {
    // brute-force solution
    public static long countNumberOfInversions(int[] nums) {
        long countInversion = 0;
        for(int i = 0; i < nums.length; i++) {
            for(int j = 0; j < nums.length; j++) {
                if(nums[i] > nums[j] && i < j) {
                    countInversion++;
                }
            }
        }
        return countInversion;
    }
    // Time Complexity: O(N^2)
    // Space Complexity: O(1)

    // optimal solution - attempt this on pen and paper with merge sort, you will
    // understand the flow
    public static long numberOfInversions(int[] nums) {
        return mergesort(nums, 0, nums.length - 1);
    }

    private static long mergesort(int[] nums, int low, int high) {
        long count = 0;
        if(low >= high) {
            return count;
        }
        int mid = (low + high) / 2;
        count += mergesort(nums, low, mid); // sort left half and count inversions
        count += mergesort(nums, mid + 1, high); // sort right half and count inversions
        count += merge(nums, low, mid, high); // merge and count inversions
        return count;
    }

    private static long merge(int[] nums, int low, int mid, int high) {
        ArrayList<Integer> temp = new ArrayList<>();
        int left = low, right = mid + 1;
        long count = 0;

        while(left <= mid && right <= high) {
            if(nums[left] <= nums[right]) {
                temp.add(nums[left]);
                left++;
            } else {
                temp.add(nums[right]);
                // here is the additional step that we add to find count inversion pairs
                // if nums[left] > nums[right] in sorted order, then remaining elements
                // after arr[left] in left half will automatically become inversion pairs
                count += (mid - left + 1);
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
            nums[i] = temp.get(i-low);
        }

        return count;
    }
    // Time Complexity: O(N logN)
    // Space Complexity: O(N) (using a temp array to store elements in sorted order)
}
