/*
 * @lc app=leetcode id=152 lang=java
 *
 * [152] Maximum Product Subarray
 */

// @lc code=start
class Solution {
    public int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;
        int n = nums.length, maxPrev = nums[0], minPrev = nums[0], result = nums[0];
        for (int i = 1; i < n; i++) {
            int tempMax = Math.max(nums[i], Math.max(maxPrev * nums[i], minPrev * nums[i]));
            minPrev = Math.min(nums[i], Math.min(maxPrev * nums[i], minPrev * nums[i]));
            maxPrev = tempMax;
            result = Math.max(result, tempMax);
        }
        return result;
    }
}
// @lc code=end

