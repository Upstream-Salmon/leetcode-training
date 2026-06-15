/*
 * @lc app=leetcode id=494 lang=java
 *
 * [494] Target Sum
 */

// @lc code=start
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for (int num : nums)
            sum += num;
        if ((sum + target) % 2 != 0)
            return 0;
        int newTarget = (sum + target) / 2;
        if (newTarget < 0)
            return 0;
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

// P + M = sum, P - M = target -> 2P = sum + target
// P = (sum + target)/2 となるような0-1ナップサック
// dp[i]の定義：合計してiを作るパターン数
// 遷移式：dp[i] += dp[i-num]
