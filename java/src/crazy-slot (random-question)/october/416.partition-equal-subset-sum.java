/*
 * @lc app=leetcode id=416 lang=java
 *
 * [416] Partition Equal Subset Sum
 */

// @lc code=start
class Solution {
    public boolean canPartition(int[] nums) {
        if (nums == null) {
            return false;
        }
        int n = nums.length;
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        if (total % 2 != 0) {
            return false;
        }
        int newTarget = total / 2;
        boolean[] dp = new boolean[newTarget + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int i = newTarget; i >= num; i--) {
                dp[i] |= dp[i - num];
            }
        }
        return dp[newTarget];
    }
}
// @lc code=end

// change problem to 0/1 knap sack : find combination which the sum of elements is total / 2;
// dp[i] is whether there are combination which sum is i;
// expression : dp[i] |= dp[i - element];
