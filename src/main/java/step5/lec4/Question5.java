package step5.lec4;

/**
 * Given two sorted arrays a and b of size m and n respectively. Find the kth element of the final sorted array.
 * Pre-requisite: Median of 2 sorted arrays
 */
public class Question5 {
    // Brute and Better solution approach is same as the previous question (Median of 2 Sorted arrays).
    // Hence it was not solved here.
    // This question mentions the Binary Search approach only
    public int kthElement(int[] a, int[] b, int k) {
        int n1 = a.length, n2 = b.length;

        // Always binary search on the smaller array
        if (n1 > n2) {
            return kthElement(b, a, k);
        }

        // left = size of the left half: exactly k elements,
        // so the kth element is the largest one on the left
        int left = k;

        // mid1 = how many of the k left-half elements come from a
        // low:  b has only n2 elements, so a must give at least k − n2 (never below 0)
        // high: a can't give more than it has (n1) or more than k in total
        int low = Math.max(0, k - n2), high = Math.min(k, n1);

        while (low <= high) {
            // mid1 = elements taken from a into the left half
            int mid1 = low + (high - low) / 2;
            // mid2 = the rest of the left half, taken from b
            int mid2 = left - mid1;

            // Values on each side of the cut; MIN/MAX when a side is empty
            int l1 = (mid1 > 0) ? a[mid1 - 1] : Integer.MIN_VALUE;  // last of a on the left
            int l2 = (mid2 > 0) ? b[mid2 - 1] : Integer.MIN_VALUE;  // last of b on the left
            int r1 = (mid1 < n1) ? a[mid1] : Integer.MAX_VALUE;     // first of a on the right
            int r2 = (mid2 < n2) ? b[mid2] : Integer.MAX_VALUE;     // first of b on the right

            // Valid configuration: every left element <= every right element.
            // Each array is already sorted, so only the cross pairs need checking.
            if (l1 <= r2 && l2 <= r1) {
                // kth element = largest on the left
                return Math.max(l1, l2);
            } else if (l1 > r2) {
                // Took too many from a: take fewer
                high = mid1 - 1;
            } else {
                // l2 > r1: took too few from a: take more
                low = mid1 + 1;
            }
        }

        return 0; // not reached for sorted input
    }
    // Time Complexity:  = O(log(min(n1, n2)))
    // Space Complexity:  = O(1)
}
