/*
 * @lc app=leetcode id=312 lang=java
 *
 * [312] Burst Balloons
 */

// @lc code=start
class Solution {
    public int maxCoins(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int[] numsExtend = new int[nums.length + 2];
        int n = numsExtend.length;
        for (int i = 0; i < n; i++) {
            if (i == 0 || i == n - 1) {
                numsExtend[i] = 1;
            } else {
                numsExtend[i] = nums[i - 1];
            }
        }
        int[][] dp = new int[n][n];
        for (int len = 3; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                for (int k = i + 1; k < j; k++) {
                    int total = dp[i][k] + dp[k][j] + numsExtend[i] * numsExtend[k] * numsExtend[j];
                    dp[i][j] = Math.max(dp[i][j], total);
                }
            }
        }
        return dp[0][n - 1];
    }
}
// @lc code=end

// dp[i][j] : max point when you burst from ith to jth baroons
