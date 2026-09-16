/*
 * @lc app=leetcode id=309 lang=java
 *
 * [309] Best Time to Buy and Sell Stock with Cooldown
 */

// @lc code=start
class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[] hold = new int[n];
        int[] sold = new int[n];
        int[] rest = new int[n];
        hold[0] = -prices[0];
        for (int i = 1; i < n; i++) {
            hold[i] = Math.max(hold[i - 1], rest[i - 1] - prices[i]);
            sold[i] = Math.max(sold[i - 1], hold[i - 1] + prices[i]);
            rest[i] = Math.max(rest[i - 1], sold[i - 1]);
        }
        return sold[n - 1];
    }
}
// @lc code=end

// hold[i] : max profit when you have stock at i
// sold[i] : max profit when you sell stock at i
// rest[i] : max profit when you have cooldown at i
// hold[i] = max(hold[i - 1], rest[i - 1] - price[i])
// sold[i] = max(sold[i - 1], hold[i - 1] + price[i])
// rest[i] = max(rest[i - 1], sold[i - 1]);
