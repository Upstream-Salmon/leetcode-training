/*
 * @lc app=leetcode id=1011 lang=java
 *
 * [1011] Capacity To Ship Packages Within D Days
 */

// @lc code=start
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n = weights.length;
        int left = 0, right = 0;
        for (int w : weights) {
            left = Math.max(left, w);
            right += w;
        }

        int minWeight = Integer.MAX_VALUE;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int dayCount = 1, currWeight = 0;
            for (int w : weights) {
                if (currWeight + w > mid) {
                    dayCount++;
                    currWeight = 0;
                }
                currWeight += w;
            }
            if (dayCount <= days) {
                minWeight = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return minWeight;
    }
}
// @lc code=end

