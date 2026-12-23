package step5.lec2;

/**
 * Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given target value.
 * If the target is not found in the array, return [-1, -1].
 */
public class Question3 {
    // brute-force solution
    public int[] searchFirstAndLastOccurrence(int[] nums, int target) {
        int first = -1, last = -1;
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == target && first == -1) {
                first = i;
                last = i;
            } else if(nums[i] == target && first != -1) {
                last = i;
            }
        }
        return new int[]{first, last};
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)

    // optimal solution - binary search without lower bound and upper bound
    public int[] searchRange(int[] nums, int target) {
        int firstOccurrence = firstOccurrenceOfTarget(nums, target);
        if(firstOccurrence == -1) {
            return new int[]{-1, -1};
        }
        int lastOccurrence = lastOccurrenceOfTarget(nums, target);
        return new int[]{firstOccurrence, lastOccurrence};
    }

    private int firstOccurrenceOfTarget(int[] nums, int x) {
        int firstOccurrence = -1;
        int low = 0, high = nums.length - 1;
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(nums[mid] == x) {
                firstOccurrence = mid;
                high = mid - 1;
            } else if(nums[mid] > x){
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return firstOccurrence;
    }

    private int lastOccurrenceOfTarget(int[] nums, int x) {
        int lastOccurrence = -1;
        int low = 0, high = nums.length - 1;
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(nums[mid] == x) {
                lastOccurrence = mid;
                low = mid + 1;
            } else if(nums[mid] < x) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return lastOccurrence;
    }
    // Time Complexity: O(log2 N) + O(log2 N)
    // Space Complexity: O(1)
}
