/*
 * @lc app=leetcode id=11 lang=java
 *
 * [11] Container With Most Water
 */

// @lc code=start
class Solution {
    public int maxArea(int[] height) {
        if (height == null || height.length < 2)
            return 0;
        int left = 0, right = height.length - 1;
        int maxArea = 0;
        while (left < right) {
            int h1 = height[left];
            int h2 = height[right];
            maxArea = Math.max(maxArea, Math.min(h1, h2) * (right - left));
            if (h1 < h2) {
                while (left < right && height[left] <= h1)
                    left++;
            } else {
                while (left < right && height[right] <= h2)
                    right--;
            }
        }
        return maxArea;
    }
}
// @lc code=end

