package step3.lec3;

import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.util.Collections;
import java.util.Arrays;

/**
 * Given an integer array nums. Return all quadruplets such that:
 *      1. a, b, c, d are all distinct valid indices of nums.
 *      2. nums[a] + nums[b] + nums[c] + nums[d] == target.
 * Notice that the solution set must not contain duplicate quadruplets.
 * One element can be a part of multiple quadruplets. The output and the quadruplets can be returned in any order.
 */
public class Question12 {
    public static List<List<Integer>> fourSumQuestion(int[] nums, int target) {
        // brute-force solution
        int n = nums.length;
        Set<List<Integer>> set = new HashSet<>();
        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                for(int k = j + 1; k < n; k++) {
                    for(int l = k + 1; k < n; k++) {
                        long sum = nums[i] + nums[j] + nums[k] + nums[l];
                        if((int) sum == target) {
                            List<Integer> tempList = new ArrayList<>();
                            tempList.add(nums[i]);
                            tempList.add(nums[j]);
                            tempList.add(nums[k]);
                            tempList.add(nums[l]);
                            Collections.sort(tempList);
                            set.add(tempList);
                        }
                    }
                }
            }
        }
        return new ArrayList<>(set);
    }
    // Time Complexity: O(N^4 x log(no. of unique quadruplets))
    // Space Complexity: O(2 x no. of the unique quadruplets)(for set data structure and list to store unique quadruplets)

    // better solution
    public List<List<Integer>> fourSumQues(int[] nums, int target) {
        // better solution - hashing
        int n = nums.length;
        Set<List<Integer>> set = new HashSet<>();
        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                Set<Integer> tempSet = new HashSet<>();
                for(int k = j + 1; k < n; k++) {
                    int fourth = target - (nums[i] + nums[j] + nums[k]);
                    if(tempSet.contains(fourth)) {
                        List<Integer> tempList = Arrays.asList(nums[i], nums[j], nums[k], fourth);
                        Collections.sort(tempList);
                        set.add(tempList);
                    }
                    tempSet.add(nums[k]); // the error
                }
            }
        }
        return new ArrayList<>(set);
    }
    // Time Complexity: O(N^3 x log(no. of unique quadruplets))
    // Space Complexity:  O(2 x no. of the unique quadruplets)(for set data structure and list to store unique quadruplets) + O(N)(storing array elements into another set)

    // optimal solution
    public static List<List<Integer>> fourSum(int[] nums, int target) {
        // optimal solution - 2 pointer
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;
        for(int i = 0; i < n; i++) {
            // skip duplicate for i
            if(i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            for(int j = i + 1; j < n; j++) {
                // skip duplicates for j
                if((j != i + 1) && (nums[j] == nums[j - 1])) {
                    continue;
                }

                // using 2 pointers: k and l
                int k = j + 1;
                int l = n - 1;
                while(k < l) {
                    long sum = nums[i] + nums[j] + nums[k] + nums[l];
                    if((int)sum < target) {
                        k++;
                    } else if ((int)sum > target) {
                        l--;
                    } else {
                        List<Integer> tempList = Arrays.asList(nums[i], nums[j], nums[k], nums[l]);
                        ans.add(tempList);
                        k++;
                        l--;
                    }

                    // skipping duplicates for k and l
                    while(k < l && nums[k] == nums[k - 1]) {
                        k++;
                    }

                    while(k < l && nums[l] == nums[l + 1]) {
                        l--;
                    }
                }
            }
        }
        return ans;
    }
    // Time Complexity: O(NlogN)+O(N^3)
    // Space Complexity: O(1)
}
