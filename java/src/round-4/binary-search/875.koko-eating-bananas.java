/*
 * @lc app=leetcode id=875 lang=java
 *
 * [875] Koko Eating Bananas
 */

// @lc code=start
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        if (piles == null || piles.length == 0)
            return 0;
        int maxPile = 0;
        for (int pile : piles) {
            maxPile = Math.max(maxPile, pile);
        }
        int left = 1, right = maxPile, minSpead = maxPile;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long eatingHour = 0;
            for (int pile : piles) {
                eatingHour += (pile + mid - 1) / mid;
            }
            if (eatingHour > h) {
                left = mid + 1;
            } else {
                minSpead = Math.min(minSpead, mid);
                right = mid - 1;
            }
        }
        return minSpead;
    }
}
// @lc code=end

