package step5.lec4;

/**
 * Given two sorted arrays arr1 and arr2 of size m and n respectively, return the median of the two sorted arrays.
 * The median is defined as the middle value of a sorted list of numbers.
 * In case the length of the list is even, the median is the average of the two middle elements.
 */
public class Question4 {
    // brute-force solution - merge sort algorithm's merge technique
    public static double medianOf2SortedArrays(int[] arr1, int[] arr2) {
        int n1 = arr1.length, n2 = arr2.length;
        int[] merged = new int[n1 + n2];
        int i = 0, j = 0, k = 0;

        // take the smaller front element from either array
        while(i < n1 && j < n2) {
            if(arr1[i] < arr2[j]) {
                merged[k++] = arr1[i++];
            } else {
                merged[k++] = arr2[j++];
            }
        }

        // copy whatever is left in arr1
        while(i < n1) {
            merged[k++] = arr1[i++];
        }

        // copy whatever is left in arr2
        while(j < n2) {
            merged[k++] = arr2[j++];
        }

        int n = n1 + n2;
        if(n % 2 == 1) {
            // odd total: exactly one middle element at index n/2
            return (double)merged[n / 2];
        } else {
            // even total: average of the two middle elements (n/2 − 1 and n/2)
            // e.g. [1 2 3 3 4 6 7 10 12 15] -> (4 + 6) / 2 = 5
            // note: the int + int happens before / 2.0, so it can overflow near 2^31
            return (double)((merged[n/2] + merged[(n/2) - 1]) / 2.0);
        }
    }
    // Time Complexity: O(n1 + n2)
    // Space Complexity: O(n1 + n2) -> may be only partially accepted in online compilers (TLE)

    // better solution - 2-pointer and 2-element approach
    public static double medianOfTowSortedArrays(int[] arr1, int[] arr2) {
        // We don't need every element, only the middle one(s).
        // Walk both arrays with pointers as if merging, count positions,
        // and remember the elements at ind1 and ind2. No extra array.
        int n1 = arr1.length, n2 = arr2.length;
        int n = n1 + n2;

        // indexes of the middle element(s) in the (imaginary) merged array
        // n = 10 -> ind1 = 4, ind2 = 5 ; n = 5 -> ind2 = 2 is the median
        // in case of n -> odd, ind2 = n/2
        int index2 = n/2, index1 = index2 - 1;
        int index2ele = 0, index1ele = 0;
        int count = 0; // current position in imaginary merged array

        int i = 0, j = 0;
        while(i < n1 && j < n2) {
            if(arr1[i] < arr2[j]) {
                if(count == index1) {
                    index1ele = arr1[i];
                }
                if(count == index2) {
                    index2ele = arr1[i];
                }
                i++;
                count++;
            } else {
                if(count == index1) {
                    index1ele = arr2[j];
                }
                if(count == index2) {
                    index2ele = arr2[j];
                }
                j++;
                count++;
            }
        }

        while(i < n1) {
            if(count == index1) {
                index1ele = arr1[i];
            }
            if(count == index2) {
                index2ele = arr1[i];
            }
            count++;
            i++;
        }

        while(j < n2) {
            if(count == index1) {
                index1ele = arr2[j];
            }
            if(count == index2) {
                index2ele = arr2[j];
            }
            count++;
            j++;
        }

        if(n % 2 == 1) {
            return (double)index2ele;
        } else {
            return (double)((index1ele + index2ele) / 2.0);
        }
    }
    // Time Complexity: O(n1 + n2)
    // Space Complexity: O(1)

    // optimal solution
    public double median(int[] arr1, int[] arr2) {
        // OPTIMAL: binary search on the partition (symmetry).
        // Split the imaginary merged array into a left half and a right half.
        // We only decide HOW MANY elements the left half takes from arr1 (mid1);
        // the rest of the left half comes from arr2 (mid2 = left − mid1).
        int n1 = arr1.length, n2 = arr2.length;

        // perform binary search on smaller array to reduce TC
        if(n1 > n2) {
            return median(arr2, arr1);
        }

        // range can be anything from 0 (take nothing from arr1) to n1 (take all from arr1)
        int low = 0, high = n1;

        // number of elements in the left half; (n1 + n2 + 1) / 2 works for both
        // odd and even totals (for odd, the extra element sits on the left)
        int left = (n1 + n2 + 1)/2;
        int n = n1 + n2;

        while(low <= high) {
            int mid1 = low + (high - low)/2; // elements taken from arr1 on left half
            int mid2 = left - mid1; // the remaining elements from arr2 on left half

            // l1 = last left element from arr1, r1 = first right element from arr1
            // l2 = last left element from arr2, r2 = first right element from arr2
            // default to -infinity / +infinity when a side takes nothing
            int l1 = (mid1 - 1 >= 0) ? arr1[mid1 - 1] : Integer.MIN_VALUE;
            int l2 = (mid2 - 1 >= 0) ? arr2[mid2 - 1] : Integer.MIN_VALUE;
            int r1 = (mid1 < n1) ? arr1[mid1] : Integer.MAX_VALUE;
            int r2 = (mid2 < n2) ? arr2[mid2] : Integer.MAX_VALUE;

            // VALID SYMMETRY: every left element <= every right element.
            // Within each array this is already true (sorted), so only the
            // cross elements need checking: l1 <= r2 and l2 <= r1
            if(l1 <= r2 && l2 <= r1) {
                if(n % 2 == 1) { // total no.of elements is odd
                    return (double)(Math.max(l1, l2));
                } else {
                    return (double)(Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
                }
            } else if(l1 > r2) {
                high = mid1 - 1;
            } else {
                low = mid1 + 1;
            }
        }

        return 0; // dummy return: a valid partition always exists for sorted input

    }
    // Time Complexity:  = O(log(min(n1, n2)))
    // Space Complexity:  = O(1)
}
