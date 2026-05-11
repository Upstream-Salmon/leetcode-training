/*
 * @lc app=leetcode id=152 lang=java
 *
 * [152] Maximum Product Subarray
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;

        int[] maxDP = new int[nums.length];
        int[] minDP = new int[nums.length];
        maxDP[0] = nums[0];
        minDP[0] = nums[0];
        int maxProduct = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int curr = nums[i];
            maxDP[i] = Math.max(curr, Math.max(maxDP[i - 1] * curr, minDP[i - 1] * curr));
            minDP[i] = Math.min(curr, Math.min(maxDP[i - 1] * curr, minDP[i - 1] * curr));
            maxProduct = Math.max(maxProduct, maxDP[i]);
        }
        return maxProduct;
    }
}
// @lc code=end

