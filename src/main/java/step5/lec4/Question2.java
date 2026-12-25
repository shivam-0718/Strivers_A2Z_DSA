package step5.lec4;

/**
 * Book Allocation
 * Given an array nums of n integers, where nums[i] represents the number of pages in the i-th book,
 * and an integer m representing the number of students, allocate all the books to the students so that:
 * - each student gets at least one book,
 * - each book is allocated to only one student, and
 * - the allocation is contiguous.
 *
 * Allocate the books to m students in such a way that the maximum number of pages assigned to a student is minimized.
 * If the allocation of books is not possible, return -1.
 */
public class Question2 {
    // brute-force solution
    public int findThePages(int[] nums, int m) {
        int n = nums.length, ans = -1;
        if(m > n) {
            return -1;
        }
        int low = max(nums), high = sum(nums);
        for(int i = low; i <= high; i++) {
            int noOfStudents = allocationToStudents(nums, i);
            if(noOfStudents <= m) {// if fewer students are there, m means still feasible because any group can be split further without exceeding limit
                ans = i;
                break;
            }
        }
        return ans;
    }

    private int max(int[] nums) {
        int maxValue = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++) {
            maxValue = Math.max(maxValue, nums[i]);
        }
        return maxValue;
    }

    private int sum(int[] nums) {
        int sum = 0;
        for(int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        return sum;
    }

    // This method returns the min number of students needed if no student can get more than maxPages
    private int allocationToStudents(int[] nums, int maxPages) {
        int students = 1, pagesAllocated = 0;
        for(int i = 0; i < nums.length; i++) {
            if(pagesAllocated + nums[i] <= maxPages) {
                pagesAllocated += nums[i];
            } else {
                students++;
                pagesAllocated = nums[i];
            }
        }
        return students;
    }
    // Time Complexity: O(sum(nums) - max(nums) * N)
    // Space Complexity: O(1)

    // optimal solution - binary search
    public int findPages(int[] nums, int m) {
        int n = nums.length;
        if(m > n) {
            return -1;
        }
        int low = max(nums), high = sum(nums);
        while(low <= high) {
            int mid = low + (high - low)/2;
            int noOfStudents = allocationToStudents(nums, mid);

            if(noOfStudents <= m) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low; // opposite polarity concept
    }
    // Time Complexity: O(log(sum(nums) - max(nums)) * N)
    // Space Complexity: O(1)
}
