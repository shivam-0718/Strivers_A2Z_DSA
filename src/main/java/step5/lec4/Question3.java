package step5.lec4;

/**
 * Given an array arr of integers. A peak element is defined as an element greater than both of its neighbors.
 * Formally, if arr[i] is the peak element, arr[i - 1] < arr[i] and arr[i + 1] < arr[i].
 * Find the index(0-based) of a peak element in the array. If there are multiple peak numbers, return the index of any peak number.
 *
 * Note:
 * - As there can be many peak values, "true" is given as output if the returned index is a peak number, otherwise the returned value of index.
 * - The first and last elements of the array can also be considered peak elements. For boundary elements, assume the missing neighbor is smaller than any possible element in the array.
 */
public class Question3 {
    // brute-force solution
    public int findThePeakElement(int[] arr) {
        int index = 0;
        for(int i = 0; i < arr.length; i++) {
            if((i == 0 || arr[i - 1] < arr[i]) && (i == arr.length - 1 || arr[i] > arr[i + 1])) {
                index = i;
            }
        }
        return index;
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)

    // optimal solution - binary search
    public int findPeakElement(int[] arr) {
        int n = arr.length;
        if(n == 1) {
            return 0;
        }
        if(arr[0] > arr[1]) {
            return 0;
        }
        if(arr[n - 1] > arr[n - 2]) {
            return n - 1;
        }
        int low = 1, high = n - 2;

        while(low <= high) {
            int mid = low + (high - low) / 2;
            if(arr[mid - 1] < arr[mid] && arr[mid] > arr[mid + 1]) {
                return mid;
            } else if(arr[mid - 1] < arr[mid]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1; // dummy return
    }
    // Time Complexity: O(log N)
    // Space Complexity: O(1)
}
