/*
 * @lc app=leetcode id=518 lang=java
 *
 * [518] Coin Change II
 */

// @lc code=start
class Solution {
    public int change(int amount, int[] coins) {
        if (coins == null || coins.length == 0)
            return 0;
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        for (int coin : coins) {
            for (int i = 0; i <= amount; i++) {
                if (i - coin < 0)
                    continue;
                dp[i] += dp[i - coin];
            }
        }
        return dp[amount];
    }
}
// @lc code=end
// dp[i]の定義: i円を作る方法が何通りあるか。
// 遷移図:dp[i] += dp[i-num];
