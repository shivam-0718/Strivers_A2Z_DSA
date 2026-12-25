package step5.lec4;

public class Question7 {
    // binary search
    public int largestSubarraySumMinimized(int[] a, int k) {
        int low = max(a), high = sum(a), ans = 0;
        while(low <= high) {
            int mid = low + (high - low)/2;
            int subArrays = minimizedLargestSum(a, mid);
            if(subArrays <= k) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    private int minimizedLargestSum(int[] a, int maxSubArraySum) {
        int ans = 1, maxSum = 0;
        for(int i = 0; i < a.length; i++) {
            if(maxSum + a[i] > maxSubArraySum) {
                ans++;
                maxSum = a[i];
            } else {
                maxSum += a[i];
            }
        }
        return ans;

    }

    private int max(int[] arr) {
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++) {
            max = Math.max(max, arr[i]);
        }
        return max;
    }

    private int sum(int[] arr) {
        int sum = 0;
        for(int i = 0; i < arr.length; i++) {
            sum += (long)arr[i];
        }
        return sum;
    }
}
