/*
 * @lc app=leetcode id=875 lang=java
 *
 * [875] Koko Eating Bananas
 */

// @lc code=start
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        if (piles == null)
            return 0;
        int maxPile = 0;
        for (int pile : piles) {
            maxPile = Math.max(maxPile, pile);
        }
        int left = 1;
        int right = maxPile;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long eatingHour = 0;
            for (int pile : piles) {
                eatingHour += (pile + mid - 1) / mid;
            }
            if (eatingHour <= h) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;

    }
}
// @lc code=end
