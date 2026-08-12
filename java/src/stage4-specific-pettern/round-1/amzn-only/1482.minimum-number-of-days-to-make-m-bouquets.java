/*
 * @lc app=leetcode id=1482 lang=java
 *
 * [1482] Minimum Number of Days to Make m Bouquets
 */

// @lc code=start
class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if (bloomDay == null || bloomDay.length < (long) k * m) {
            return -1;
        }
        int n = bloomDay.length;
        int left = Integer.MAX_VALUE, right = 0;
        for (int day : bloomDay) {
            left = Math.min(left, day);
            right = Math.max(right, day);
        }
        int minBloomDay = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int bouquets = 0, count = 0;
            for (int day : bloomDay) {
                if (day <= mid) {
                    count++;
                    if (count == k) {
                        bouquets++;
                        count = 0;
                    }
                } else {
                    count = 0;
                }
            }
            if (bouquets >= m) {
                minBloomDay = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return minBloomDay;
    }
}
// @lc code=end
