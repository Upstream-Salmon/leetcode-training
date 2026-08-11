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
        int n = weights.length;
        int totalWeights = 0, maxWeight = 0;
        for (int weight : weights) {
            totalWeights += weight;
            maxWeight = Math.max(maxWeight, weight);
        }
        int left = maxWeight, right = totalWeights;
        int res = right;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int curr = 0, dayCount = 1;
            for (int weight : weights) {
                if (curr + weight <= mid) {
                    curr += weight;
                } else {
                    dayCount++;
                    curr = weight;
                }
            }
            if (days >= dayCount) {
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

