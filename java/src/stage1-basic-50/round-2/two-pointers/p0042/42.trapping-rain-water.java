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

        int rainAmount = 0;
        int left = 1;
        int right = height.length - 2;
        int leftMax = height[0];
        int rightMax = height[height.length - 1];
        while (left <= right) {
            if (leftMax < rightMax) {
                leftMax = Math.max(leftMax, height[left]);
                rainAmount += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                rainAmount += rightMax - height[right];
                right--;
            }
        }
        return rainAmount;
    }
}
// @lc code=end
