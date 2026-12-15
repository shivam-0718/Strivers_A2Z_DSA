package step3.lec3;

import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Collections;
import java.util.Arrays;

/**
 * Given an integer array nums. Return all triplets such that:
 *      1. i != j, i != k, and j != k
 *      2. nums[i] + nums[j] + nums[k] == 0.
 * Notice that the solution set must not contain duplicate triplets.
 * One element can be a part of multiple triplets. The output and the triplets can be returned in any order.
 */
public class Question11 {
    // brute-force solution
    public static List<List<Integer>> threeSumQuestion(int[] nums) {
        Set<List<Integer>> set = new LinkedHashSet<>(); // to store unique triplets
        for(int i = 0; i < nums.length; i++) {
            for(int j = i + 1; j < nums.length; j++) {
                for(int k = j + 1; k < nums.length; k++) {
                    if(nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> tempList = List.of(nums[i], nums[j], nums[k]);
                        Collections.sort(tempList); // sorting tempList to handle duplicate triplets
                        set.add(tempList); // adding sorted triplet to set. this will ensure avoiding duplicate triplets
                    }
                }
            }
        }
        return new ArrayList<>(set); // adding set into the List
    }
    // Time Complexity: O(N^3 x log(no. of unique triplets))
    // Space Complexity: O(2 x no. of the unique triplets)(for set data structure and list to store unique triplets)

    // better solution
    public static List<List<Integer>> threeSumQues(int[] nums) {
        Set<List<Integer>> set = new LinkedHashSet<>(); // for storing unique triplets

        for (int i = 0; i < nums.length; i++) {
            Set<Integer> innerSet = new HashSet<>();// tracking nums[j] for two sum
            for (int j = i + 1; j < nums.length; j++) {
                int third = -(nums[i] + nums[j]);
                // if third present in innerSet, then we found the triplet
                if (innerSet.contains(third)) {
                    List<Integer> tempList = new ArrayList<>(); // addition of triplet numbers in tempList
                    tempList.add(nums[i]);
                    tempList.add(nums[j]);
                    tempList.add(third);
                    Collections.sort(tempList); // sorting the tempList to avoid duplicate triplets
                    set.add(tempList); // adding tempList into set
                }
                innerSet.add(nums[j]); // adding nums[j] into inner set
            }
        }
        return new ArrayList<>(set); // adding unique triplets set into ans list and returning the same
    }
    // Time Complexity: O(N^2 x log(no. of unique triplets))
    // Space Complexity:  O(2 x no. of the unique triplets)(for set data structure and list to store unique triplets) + O(N)(storing array elements into another set)

    // optimal solution
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums); // sorting the given array
        for(int i = 0; i < nums.length; i++) {
            if(i > 0 && nums[i] == nums[i - 1]) { // skipping duplicates
                continue;
            }
            int j = i + 1, k = nums.length - 1;
            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                if(sum < 0) {
                    j++;
                } else if(sum > 0) {
                    k--;
                } else { // found triplet
                    List<Integer> tempList = new ArrayList<>();
                    tempList.add(nums[i]);
                    tempList.add(nums[j]);
                    tempList.add(nums[k]);
                    ans.add(tempList);
                    j++;
                    k--;
                    while(j < k && nums[j] == nums[j - 1]) { // skipping duplicates for j and k
                        j++;
                    }
                    while(j < k && nums[k] == nums[k + 1]) {
                        k--;
                    }
                }
            }
        }
        return ans;
    }
    // Time Complexity: O(NlogN)+O(N^2)
    // Space Complexity: O(1)
}