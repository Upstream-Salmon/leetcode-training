/*
 * @lc app=leetcode id=1648 lang=java
 *
 * [1648] Sell Diminishing-Valued Colored Balls
 */

// @lc code=start
class Solution {
    public int maxProfit(int[] inventory, int orders) {
        int n = inventory.length, MOD = 1_000_000_007;
        int left = 1, right = 0;
        for (int inv : inventory) {
            right = Math.max(right, inv);
        }
        int threshold = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long ball = 0;
            for (int inv : inventory) {
                if (inv > mid)
                    ball += inv - mid;
            }
            if (ball <= orders) {
                threshold = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        long profit = 0, count = 0;
        for (int inv : inventory) {
            if (inv > threshold) {
                long currVal = (long) (inv + threshold + 1) * (inv - threshold) / 2;
                profit = (profit + currVal) % MOD;
                count += (long) inv - threshold;
            }
        }
        if (orders > count) {
            profit = (profit + (threshold * (orders - count))) % MOD;
        }
        return (int) profit;
    }
}
// @lc code=end

