/*
 * @lc app=leetcode id=309 lang=java
 *
 * [309] Best Time to Buy and Sell Stock with Cooldown
 */

// @lc code=start
class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int holdPrev = -prices[0], soldPrev = 0, restPrev = 0;
        for (int i = 1; i < n; i++) {
            int holdCurr = Math.max(holdPrev, restPrev - prices[i]);
            int soldCurr = holdPrev + prices[i];
            int restCurr = Math.max(soldPrev, restPrev);
            holdPrev = holdCurr;
            soldPrev = soldCurr;
            restPrev = restCurr;
        }
        return Math.max(soldPrev, restPrev);
    }
}
// @lc code=end

// iにおける、株を持った場合の最大利益をhold[i]
// iにおいて、株を売った場合の最大利益をsold[i]
// iにおいて、何もしていない場合の最大利益をrest[i]
// 遷移式：hold[i] = max(hold[i-1],rest[i-1]-nums[i])
// sold[i] = hold[i-1] + nums[i]
// rest[i] = max(sold[i-1],rest[i-1])
