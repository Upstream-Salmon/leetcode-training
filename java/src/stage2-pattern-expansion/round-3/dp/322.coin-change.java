/*
 * @lc app=leetcode id=322 lang=java
 *
 * [322] Coin Change
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public int coinChange(int[] coins, int amount) {
        if (coins == null || coins.length == 0)
            return 0;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int coin : coins) {
            for (int j = coin; j <= amount; j++) {
                dp[j] = Math.min(dp[j], dp[j - coin] + 1);
            }
        }
        return dp[amount] != amount + 1 ? dp[amount] : -1;
    }
}
// @lc code=end

// dp[i]の定義：iを作るための最小コイン数
// 遷移式：dp[i] = min(dp[i], dp[i-coin] + 1);
// 0-1ではないナップサック問題。重複は特に問わない。
