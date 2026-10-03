/*
 * @lc app=leetcode id=494 lang=java
 *
 * [494] Target Sum
 */

// @lc code=start
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        if (nums == null) {
            return 0;
        }
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        if (totalSum < Math.abs(target)) {
            return 0;
        }
        if ((totalSum - target) % 2 != 0) {
            return 0;
        }
        int newTarget = (totalSum - target) / 2;
        int[] dp = new int[newTarget + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int i = newTarget; i >= num; i--) {
                dp[i] += dp[i - num];
            }
        }
        return dp[newTarget];
    }
}
// @lc code=end

// pls + minus = totalSum
// pls - minus = target
// 2pls = totalSum + target
// pls = (totalSum + target) / 2;

// dp[i] : the combi num whose sum is equal to i
