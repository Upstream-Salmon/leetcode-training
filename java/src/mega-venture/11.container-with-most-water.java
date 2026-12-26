/*
 * @lc app=leetcode id=11 lang=java
 *
 * [11] Container With Most Water
 */

// @lc code=start

class Solution {
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int maxWater = 0;
        while (left < right) {
            int width = right - left;
            if (height[left] <= height[right]) {
                maxWater = Math.max(maxWater, width * height[left]);
                left++;
            } else {
                maxWater = Math.max(maxWater, width * height[right]);
                right--;
            }
        }
        return maxWater;
    }
}
// @lc code=end
