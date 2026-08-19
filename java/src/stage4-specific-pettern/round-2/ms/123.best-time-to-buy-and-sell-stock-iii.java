/*
 * @lc app=leetcode id=123 lang=java
 *
 * [123] Best Time to Buy and Sell Stock III
 */

// @lc code=start
class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[] hold1 = new int[n];
        int[] sold1 = new int[n];
        int[] hold2 = new int[n];
        int[] sold2 = new int[n];
        hold1[0] = -prices[0];
        hold2[0] = -prices[0];
        for (int i = 1; i < n; i++) {
            hold1[i] = Math.max(hold1[i - 1], -prices[i]);
            sold1[i] = Math.max(sold1[i - 1], hold1[i - 1] + prices[i]);
            hold2[i] = Math.max(hold2[i - 1], sold1[i - 1] - prices[i]);
            sold2[i] = Math.max(sold2[i - 1], hold2[i - 1] + prices[i]);
        }
        return sold2[n - 1];
    }
}
// @lc code=end
