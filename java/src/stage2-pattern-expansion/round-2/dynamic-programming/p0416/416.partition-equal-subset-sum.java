/*
 * @lc app=leetcode id=416 lang=java
 *
 * [416] Partition Equal Subset Sum
 */

// @lc code=start
class Solution {
    public boolean canPartition(int[] nums) {
        if (nums == null)
            return true;
        int total = 0, target = 0;
        for (int num : nums)
            total += num;
        if (total % 2 != 0) {
            return false;
        } else {
            target = total / 2;
        }
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int j = target; j >= num; j--) {
                if (dp[j - num])
                    dp[j] = true;
            }
        }
        return dp[target];
    }
}
// @lc code=end

// dp[j]の定義：jがnumsで作れるかどうか
// 遷移式：dp[j] = dp[j] || dp[j-num]
