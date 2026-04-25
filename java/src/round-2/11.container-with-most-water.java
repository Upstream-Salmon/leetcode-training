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
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;
        while (left < right) {
            int lowerLine = Math.min(height[left], height[right]);
            int currArea = lowerLine * (right - left);
            maxArea = Math.max(maxArea, currArea);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}
// @lc code=end
