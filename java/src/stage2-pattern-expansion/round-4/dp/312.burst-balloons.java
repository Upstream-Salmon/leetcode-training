/*
 * @lc app=leetcode id=312 lang=java
 *
 * [312] Burst Balloons
 */

// @lc code=start
class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] neoNums = new int[n + 2];
        System.arraycopy(nums, 0, neoNums, 1, n);
        neoNums[0] = 1;
        neoNums[n + 1] = 1;
        int[][] dp = new int[n + 2][n + 2];
        for (int len = 1; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len + 1;
                for (int k = i + 1; k < j; k++) {
                    dp[i][j] = Math.max(dp[i][j],
                            dp[i][k] + neoNums[i] * neoNums[k] * neoNums[j] + dp[k][j]);
                }
            }
        }
        return dp[0][n + 1];
    }
}
// @lc code=end

// dp[i][j]の定義：nums[i]とnums[j]の間の風船を全て割った際のポイント数。
// 遷移式：dp[i][j] = dp[i][k] +nums[i]* nums[k]*nums[j]+dp[k][j]
// i + len + 1 <= n + 1 -> i <= n -len
