/*
 * @lc app=leetcode id=122 lang=java
 *
 * [122] Best Time to Buy and Sell Stock II
 */

// @lc code=start
class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[] hold = new int[n];
        int[] sold = new int[n];
        hold[0] = -prices[0];
        for (int i = 1; i < n; i++) {
            hold[i] = Math.max(hold[i - 1], sold[i - 1] - prices[i]);
            sold[i] = Math.max(hold[i - 1] + prices[i], sold[i - 1]);
        }
        return sold[n - 1];
    }
}

// dpの定義：hold[i] = Math.max(hold[i - 1], sold[i - 1] - prices[i]),
// sold[i] = hold[i - 1] + prices[i]
// @lc code=end

