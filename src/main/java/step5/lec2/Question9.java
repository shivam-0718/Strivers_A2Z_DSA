package step5.lec2;

/**
 * You are given a sorted array of integers arr and an integer target.
 * Your task is to determine how many times target appears in arr.
 * Return the count of occurrences of target in the array.
 */
public class Question9 {
    public int countOccurrences(int[] arr, int target) {
        int firstOccurrence = firstOccurrence(arr, target);
        if(firstOccurrence == -1) {
            return 0;
        }
        int lastOccurrence = lastOccurrence(arr, target);
        return lastOccurrence - firstOccurrence + 1;
    }

    private int firstOccurrence(int[] arr, int target) {
        int index = -1, low = 0, high = arr.length - 1;
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(arr[mid] == target) {
                index = mid;
                high = mid - 1;
            } else if (arr[mid] < target){
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return index;
    }

    private int lastOccurrence(int[] arr, int target) {
        int index = -1, low = 0, high = arr.length - 1;
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(arr[mid] == target) {
                index = mid;
                low = mid + 1;
            } else if(arr[mid] < target){
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return index;
    }
    // Time Complexity: O(log2 N)
    // Space Complexity: O(1)
}
