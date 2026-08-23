/*
 * @lc app=leetcode id=1482 lang=java
 *
 * [1482] Minimum Number of Days to Make m Bouquets
 */

// @lc code=start
class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        if (n < (long) m * k) {
            return -1;
        }
        int left = bloomDay[0], right = 0;
        for (int b : bloomDay) {
            left = Math.min(left, b);
            right = Math.max(right, b);
        }
        int res = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int bouquets = 0, currFlower = 0;
            for (int i = 0; i < n; i++) {
                if (bloomDay[i] <= mid) {
                    currFlower++;
                    if (currFlower == k) {
                        bouquets++;
                        currFlower = 0;
                    }
                } else {
                    currFlower = 0;
                }
            }
            if (bouquets >= m) {
                res = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return res;
    }
}
// @lc code=end

