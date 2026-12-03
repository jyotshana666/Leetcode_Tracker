class Solution {
    public int rob(int[] nums) {
        int n = nums.length - 1;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return dp[n] = help(n, nums, dp);
    }

    private int help(int i, int[] nums, int[] dp) {
        if(i < 0) return 0;

        if(dp[i] != -1) {
            return dp[i];
        }        

        if(i == 0) return nums[i];

        int pick = nums[i] + help(i - 2, nums, dp);
        int nonPick = 0 + help(i - 1, nums, dp);

        return dp[i] = Math.max(pick, nonPick);
    }
}