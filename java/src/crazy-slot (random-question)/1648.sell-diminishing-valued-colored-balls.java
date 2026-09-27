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
        int n = inventory.length;
        long MOD = 1_000_000_007;
        int left = 0, right = 0;
        for (int inv : inventory) {
            right = Math.max(right, inv);
        }
        int border = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long balls = 0, totalVal = 0;
            for (int inv : inventory) {
                if (inv <= mid) {
                    continue;
                }
                long currBall = inv - mid;
                balls = balls + currBall;
            }
            if (balls <= orders) {
                border = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        long totalVal = 0, counts = 0;
        for (int inv : inventory) {
            if (inv <= border) {
                continue;
            }
            counts = (counts + (inv - border)) % MOD;
            totalVal = (totalVal + ((long) (border + 1) + inv) * (inv - border) / 2) % MOD;
        }
        if (counts < orders) {
            totalVal = (totalVal + (long) (orders - counts) * border) % MOD;
        }
        return (int) totalVal;
    }
}
// @lc code=end

