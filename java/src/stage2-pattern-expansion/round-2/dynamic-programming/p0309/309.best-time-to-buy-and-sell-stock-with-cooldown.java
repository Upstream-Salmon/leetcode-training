/*
 * @lc app=leetcode id=309 lang=java
 *
 * [309] Best Time to Buy and Sell Stock with Cooldown
 */

// @lc code=start
class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length == 0)
            return 0;
        int n = prices.length;
        int[] hold = new int[n];
        int[] sold = new int[n];
        int[] reset = new int[n];
        hold[0] = -prices[0];
        for (int i = 1; i < n; i++) {
            hold[i] = Math.max(hold[i - 1], reset[i - 1] - prices[i]);
            sold[i] = hold[i - 1] + prices[i];
            reset[i] = Math.max(reset[i - 1], sold[i - 1]);
        }
        return Math.max(sold[n - 1], reset[n - 1]);
    }
}
// @lc code=end

// hold[i]の定義：i日における保有時の最大利益
// 遷移式：hold[i]=max(hold[i-1],reset[i-1]-prices[i])
// sold[i]の定義：i日における売却時の最大利益
// 遷移式：sold[i]=hold[i-1]+prices[i]
// reset[i]の定義：i日において株を保有しておらず、今日新しく株を買わなかった場合の最大利益
// 遷移式：reset[i]=max(reset[i-1],sold[i-1])
