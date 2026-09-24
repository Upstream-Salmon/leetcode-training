/*
 * @lc app=leetcode id=121 lang=java
 *
 * [121] Best Time to Buy and Sell Stock
 */

// @lc code=start
class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int maxProfit = 0;
        int floorPrice = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            floorPrice = Math.min(floorPrice, prices[i]);
            maxProfit = Math.max(maxProfit, prices[i] - floorPrice);
        }
        return maxProfit;
    }
}
// @lc code=end

