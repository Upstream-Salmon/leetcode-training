/*
 * @lc app=leetcode id=416 lang=java
 *
 * [416] Partition Equal Subset Sum
 */

// @lc code=start
class Solution {
    public boolean canPartition(int[] nums) {
        if (nums.length < 2)
            return false;
        int numTotal = 0;
        for (int num : nums)
            numTotal += num;
        if (numTotal % 2 != 0)
            return false;
        int target = numTotal / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int i = target; i >= num; i--) {
                if (dp[i] || dp[i - num]) {
                    dp[i] = true;
                }
            }
            if (dp[target])
                return true;
        }
        return false;
    }
}
// @lc code=end

