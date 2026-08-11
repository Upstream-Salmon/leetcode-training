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
        long MOD = 1_000_000_007;
        int left = 0, right = 0;
        for (int count : inventory) {
            right = Math.max(right, count);
        }
        long threshold = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (countBall(inventory, mid) <= orders) {
                threshold = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        long totalProfit = 0, soldOrders = 0;
        for (int count : inventory) {
            if (count > threshold) {
                long numBalls = count - threshold;
                long sum = (count + (threshold + 1)) * numBalls / 2;
                totalProfit = (totalProfit + sum) % MOD;
                soldOrders += numBalls;
            }
        }
        if (soldOrders < orders) {
            long ex = orders - soldOrders;
            totalProfit = (totalProfit + ex * threshold) % MOD;
        }
        return (int) (totalProfit % MOD);
    }

    private long countBall(int[] inventory, int threshold) {
        long res = 0;
        for (int count : inventory) {
            if (count > threshold) {
                res += count - threshold;
            }
        }
        return res;
    }
}

// binary search : 最後に売ったボールの最低価格。
// @lc code=end

