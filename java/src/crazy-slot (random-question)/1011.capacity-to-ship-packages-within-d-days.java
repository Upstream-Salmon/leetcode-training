/*
 * @lc app=leetcode id=1011 lang=java
 *
 * [1011] Capacity To Ship Packages Within D Days
 */

// @lc code=start
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        if (weights == null || weights.length == 0) {
            return 0;
        }
        int left = 1, right = 0;
        for (int w : weights) {
            left = Math.max(left, w);
            right += w;
        }
        int leastWeightCapacity = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int ships = 1, currWeight = 0;
            for (int w : weights) {
                if (currWeight + w <= mid) {
                    currWeight += w;
                } else {
                    ships++;
                    currWeight = w;
                }
            }
            if (ships <= days) {
                leastWeightCapacity = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return leastWeightCapacity;
    }
}
// @lc code=end

