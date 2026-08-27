/*
 * @lc app=leetcode id=1648 lang=java
 *
 * [1648] Sell Diminishing-Valued Colored Balls
 */

// @lc code=start
class Solution {
    public int maxProfit(int[] inventory, int orders) {
        if (inventory == null || inventory.length == 0) {
            return 0;
        }
        int MOD = 1_000_000_007;
        int left = 0, right = 0;
        for (int inv : inventory) {
            right = Math.max(right, inv);
        }
        int thresholdVal = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long total = 0;
            for (int inv : inventory) {
                if (inv > mid) {
                    total += inv - mid;
                }
            }
            if (orders >= total) {
                thresholdVal = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        long profit = 0, count = 0;
        for (int inv : inventory) {
            if (inv > thresholdVal) {
                int currCount = (inv - thresholdVal);
                count += currCount;
                long currProfit = (long) (inv + thresholdVal + 1) * currCount / 2;
                profit = (profit + currProfit) % MOD;
            }
        }
        if (count < orders) {
            profit = (profit + (orders - count) * thresholdVal) % MOD;
        }
        return (int) profit;
    }
}
// @lc code=end

