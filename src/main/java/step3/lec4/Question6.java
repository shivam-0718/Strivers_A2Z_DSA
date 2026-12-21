package step3.lec4;

import java.util.Arrays;

/**
 * Given two integer arrays nums1 and nums2. Both arrays are sorted in non-decreasing order.
 * Merge both the arrays into a single array sorted in non-decreasing order.
 * <p>
 * - The final sorted array should be stored inside the array nums1, and it should be done in-place.
 * - nums1 has a length of m + n, where the first m elements denote the elements of nums1 and rest are 0s.
 * - nums2 has a length of n.
 * </p>
 */
public class Question6 {
    // brute-force solution
    public static void mergeTwoArrays(int[] nums1, int m, int[] nums2, int n) {
        int[] merged = new int[m + n];
        int left = 0, right = 0, index = 0;

        while(left < m && right < n) {
            if(nums1[left] <= nums2[right]) {
                merged[index] = nums1[left];
                left++;
                index++;
            } else {
                merged[index] = nums2[right];
                right++;
                index++;
            }
        }

        while(left < m) {
            merged[index] = nums1[left];
            left++;
            index++;
        }

        while(right < n) {
            merged[index] = nums2[right];
            right++;
            index++;
        }

        for(int i = 0; i < nums1.length; i++) {
            nums1[i] = merged[i];
        }
    }
    // Time Complexity: O(N+M) + O(N+M) (first one for copying elements into temp array, and other one for filling back nums1)
    // Space Complexity: O(N+M)

    // optimal solution 1
    public static void mergeTwoArraysSortedOrder(int[] nums1, int m, int[] nums2, int n) {
        int left = m - 1, right = 0;
        while(left >= 0 && right < n) {
            if(nums1[left] > nums2[right]) {
                int temp = nums1[left];
                nums1[left] = nums2[right];
                nums2[right] = temp;
                left--;
                right++;
            } else {
                break;
            }
        }

        Arrays.sort(nums1, 0, m);
        Arrays.sort(nums2);

        for(int i = m; i < m + n; i++) {
            nums1[i] = nums2[i - m];
        }
    }
    // Time Complexity: O(min(N, M)) + O(N logN) + O(M logM) + O(N)
    // (O(min(N, M)) is for swapping the array elements. O(N logN) and O(M logM) are for sorting the two arrays.
    // Another O(N) is added to copy the elements from the 2nd list to the 1st list.)
    // Space Complexity: O(1)

    // optimal solution 2
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int len = m + n;
        int gap = (len / 2) + (len % 2);

        while(gap > 0) {
            int left = 0, right = left + gap;

            while(right < len) {
                // left in nums1[] and right in nums2[]
                if(left < m && right >= m) {
                    swapIfGreater(nums1, nums2, left, right - m);
                }
                // When both pointers in nums2[]
                else if(left >= m) {
                    swapIfGreater(nums2, nums2, left - m, right - m);
                }
                // when both pointers in nums1[]
                else {
                    swapIfGreater(nums1, nums1, left, right);
                }
                left++;
                right++;
            }

            if(gap == 1)
                break;
            gap = (gap / 2) + (gap % 2);
        }

        for(int i = m; i < m + n; i++) {
            nums1[i] = nums2[i - m];
        }
    }

    private static void swapIfGreater(int[] nums1, int[] nums2, int index1, int index2) {
        if(nums1[index1] > nums2[index2]) {
            int temp = nums1[index1];
            nums1[index1] = nums2[index2];
            nums2[index2] = temp;
        }
    }
    // Time Complexity: O((N+M) * log(N+M)) (since the gap halves from about N+M down to 1, the outer loop runs O(log(N+M)) times,
    // and each of those passes scans at most N+M elements in the inner loop, so the total time is O((N+M) * log(N+M)))
    // Space Complexity: O(1)
}
