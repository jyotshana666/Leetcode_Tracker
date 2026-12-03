// Brute Force

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int window = 0;

        // Build intial window
        for(int i = 0; i < k; i++) {
            window += nums[i];
        }

        // Set the window as the current maxSum
        double maxSum = window;

        // Slide the window
        for(int i = k; i < n; i++) {
            window = window + nums[i] - nums[i - k];
            maxSum = Math.max(window, maxSum);
        }
        return (double) maxSum / k;
    }
}