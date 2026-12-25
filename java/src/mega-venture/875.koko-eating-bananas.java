/*
 * @lc app=leetcode id=875 lang=java
 *
 * [875] Koko Eating Bananas
 */

// @lc code=start
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1, right = 0;
        for (int pile : piles) {
            right = Math.max(right, pile);
        }
        int minAmountPerHour = right;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long totalHour = 0;
            for (int p : piles) {
                totalHour += ((long) p + mid - 1) / mid;
            }
            if (totalHour <= h) {
                minAmountPerHour = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return minAmountPerHour;
    }
}
// @lc code=end
