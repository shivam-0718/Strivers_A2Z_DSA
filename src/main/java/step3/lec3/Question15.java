package step3.lec3;

/**
 * A permutation of an array of integers is an arrangement of its members into a sequence or linear order.
 * <p>
 * For example, for arr = [1,2,3], the following are all the permutations of arr:
 * [1,2,3], [1,3,2], [2,1,3], [2,3,1], [3,1,2], [3,2,1].
 * </p>
 * <p><</p>
 * The next permutation of an array of integers is the next lexicographically greater permutation of its integers.
 * More formally, if all the permutations of the array are sorted in lexicographical order, then the next permutation of that array is the permutation that follows it in the sorted order.
 * If such arrangement is not possible (i.e., the array is the last permutation), then rearrange it to the lowest possible order (i.e., sorted in ascending order).
 * </p>
 * You must rearrange the numbers in-place and use only constant extra memory.
 */
public class Question15 {
    // brute-force solution: Did NOT solve with Brute-force to submit as that will give TLE and not applicable for interviews
    // you can explain the thought process for the same
    // refer the optimal solution below

    // optimal solution
    public static void nextPermutation(int[] nums) {
        int n = nums.length, index = -1;

        // Step 1: finding the checkpoint
        for(int i = n - 2; i >= 0; i--) {
            if(nums[i] < nums[i + 1]) {
                index = i;
                break;
            }
        }

        // if there is no index value assigned, then reverse the given array
        if(index == -1) {
            reverse(nums, 0, n - 1);
            return; // important to return from here
        }

        // 2. Find the smallest element, slightly greater than nums[index]
        for(int i = n - 1; i >= index; i--) {
            if(nums[i] > nums[index]) {
                swap(nums, i, index);
                break; // important to break out once you find the above condition and swap the two numbers
            }
        }

        // 3. Sort remaining elements in sorted order
        reverse(nums, index + 1, n - 1);
    }

    private static void reverse(int[] arr, int start, int end) {
        while(start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    private static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
}
