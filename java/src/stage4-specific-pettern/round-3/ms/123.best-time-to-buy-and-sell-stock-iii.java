/*
 * @lc app=leetcode id=123 lang=java
 *
 * [123] Best Time to Buy and Sell Stock III
 */

// @lc code=start
class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int hold1Prev = -prices[0], sold1Prev = 0, hold2Prev = -prices[0], sold2Prev = 0;
        int hold1 = 0, sold1 = 0, hold2 = 0, sold2 = 0;
        for (int i = 1; i < n; i++) {
            hold1 = Math.max(hold1Prev, -prices[i]);
            sold1 = Math.max(sold1Prev, hold1Prev + prices[i]);
            hold2 = Math.max(hold2Prev, sold1Prev - prices[i]);
            sold2 = Math.max(sold2Prev, hold2Prev + prices[i]);
            hold1Prev = hold1;
            sold1Prev = sold1;
            hold2Prev = hold2;
            sold2Prev = sold2;
        }
        return sold2Prev;
    }
}
// @lc code=end
