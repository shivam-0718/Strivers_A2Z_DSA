package step3.lec3;

import java.util.HashMap;
import java.util.Map;

/**
 * Given an array nums consisting of only 0, 1, or 2. Sort the array in non-decreasing order.
 * The sorting must be done in-place, without making a copy of the original array.
 */
public class Question13 {
    // brute-force solution: Use in-built Arrays.sort()
    // Time Complexity: O(N log N)
    // Space Complexity: O(1)

    // better solution
    public void sortZeroOneTwoElements(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        // pre-computation
        for(int i = 0; i < nums.length; i++) {
            int key = nums[i];
            int freq = 0;
            if(map.containsKey(key)) {
                freq = map.get(key);
            }
            freq++;
            map.put(key, freq);
        }

        // finding the frequencies of 0, 1 and 2
        int count0s = map.getOrDefault(0, 0);
        int count1s = map.getOrDefault(1, 0);

        // placing 0, 1 and 2 as per their count into the same array
        for(int i = 0; i < count0s; i++) {
            nums[i] = 0;
        }

        for(int i = count0s; i < (count0s + count1s); i++){
            nums[i] = 1;
        }

        for(int i = count0s + count1s; i < nums.length; i++) {
            nums[i] = 2;
        }
    }
    // Time Complexity: O(N)+O(N) = O(2N)(one traversal for counting elements, and other to place the elements)
    // Space Complexity: O(N)(for HashMap)

    // optimal solution: Dutch National Flag Algorithm
    public static void sortZeroOneTwo(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;

        while(mid <= high) {
            if(nums[mid] == 0) {
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                low++;
                mid++;
            } else if(nums[mid] == 1) {
                mid++;
            } else {
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)
}
