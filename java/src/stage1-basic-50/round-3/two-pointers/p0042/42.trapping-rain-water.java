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
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        while (left < right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);
            if (leftMax < rightMax) {
                rainAmount += leftMax - height[left];
                left++;
            } else {
                rainAmount += rightMax - height[right];
                right--;
            }
        }
        return rainAmount;

    }
}
// @lc code=end

