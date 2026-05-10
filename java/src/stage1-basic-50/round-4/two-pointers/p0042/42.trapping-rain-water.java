/*
 * @lc app=leetcode id=42 lang=java
 *
 * [42] Trapping Rain Water
 */

// @lc code=start
class Solution {
    public int trap(int[] height) {
        if (height == null || height.length < 3)
            return 0;
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int trap = 0;
        while (left < right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);
            if (leftMax < rightMax) {
                trap += leftMax - height[left++];
            } else {
                trap += rightMax - height[right--];
            }
        }
        return trap;
    }
}
// @lc code=end

