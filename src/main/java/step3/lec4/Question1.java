package step3.lec4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Given an integer array nums of size n. Return all elements which appear more than n/3 times in the array.
 * The output can be returned in any order.
 */
public class Question1 {
    // brute-force solution
    public static List<Integer> majorityElement2(int[] nums) {
        // brute-force solution
        int n = nums.length;
        List<Integer> ans = new ArrayList<>();
        int minCount = (n / 3);

        for(int i = 0; i < n; i++) {
            if(ans.isEmpty() || ans.getFirst() != nums[i]) {
                int count = 0;
                for(int j = 0; j < n; j++) {
                    if(nums[j] == nums[i]) {
                        count++;
                    }
                }
                if(count > minCount) {
                    ans.add(nums[i]);
                }
            }
            if(ans.size() == 2) {
                break;
            }
        }
        return ans;
    }
    // Time Complexity: O(N^2)
    // Space Complexity: O(1)

    // better solution
    public static List<Integer> majorityElement2Two(int[] nums) {
        // better solution - hashing
        Map<Integer, Integer> map = new HashMap<>();
        int n = nums.length,  minCount = n/3;
        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            int freq = 0;
            if(map.containsKey(nums[i])) {
                freq = map.get(nums[i]);
            }
            freq++;
            map.put(nums[i], freq);
        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if(entry.getValue() > minCount) {
                ans.add(entry.getKey());
            }
        }
        return ans;
    }
    // Time Complexity: O(N logN)(for average and best case, if we use unordered map), O(N^2)(for worst case)
    // Space Complexity: O(N)

    // optimal solution
    public static List<Integer> majorityElementTwo(int[] nums) {
        // optimal solution, Moore's voting algorithm
        int count1 = 0, el1 = 0, count2 = 0, el2 = 0;
        for(int i = 0; i < nums.length; i++) {
            if(count1 == 0 && nums[i] != el2) {
                el1 = nums[i];
                count1++;
            } else if(count2 == 0 && nums[i] != el1) {
                el2 = nums[i];
                count2++;
            } else if(el1 == nums[i]) {
                count1++;
            } else if(el2 == nums[i]) {
                count2++;
            } else {
                count1--;
                count2--;
            }
        }

        // checking el1 and el2 count, whether they are correct elements to be added or not
        List<Integer> ans = new ArrayList<>();
        count1 = 0;
        count2 = 0;

        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == el1) {
                count1++;
            } else if(nums[i] == el2) {
                count2++;
            }
        }

        if(count1 > (nums.length / 3)) {
            ans.add(el1);
        }

        if(count2 > (nums.length / 3)) {
            ans.add(el2);
        }

        return ans;
    }
}
