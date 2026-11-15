/*
 * @lc app=leetcode id=518 lang=java
 *
 * [518] Coin Change II
 */

// @lc code=start
class Solution {
    public int change(int amount, int[] coins) {
        if (coins == null || coins.length == 0) {
            return 0;
        }
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] += dp[i - coin];
            }
        }
        return dp[amount];
    }
}
// @lc code=end

// dp[i] += dp[i - coin]

// [1,2,5] amount 5
// 5 : 4
// 4 : 3
// 3 : 2
// 2 : 2
// 1 : 1
// 0 : 1

// coin 1
// coin 2
// coin 5
