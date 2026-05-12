/*
 * @lc app=leetcode id=494 lang=java
 *
 * [494] Target Sum
 */

// @lc code=start
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        if (nums == null || nums.length == 0)
            return 0;
        int sum = 0;
        for (int num : nums)
            sum += num;
        if (((sum + target) % 2 != 0 || Math.abs(target) > sum))
            return 0;
        int targetNeo = (sum + target) / 2;
        int[] dp = new int[targetNeo + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int i = targetNeo; i >= num; i--) {
                dp[i] += dp[i - num];
            }
        }
        return dp[targetNeo];
    }
}
// @lc code=end

// P+M=sum
// P-M=target
// 2P = sum+target
// P = (sum+target)/2

// dp[i]の定義:足してiになるような数は何通りあるか。
// dp[i]=dp[i-num]
