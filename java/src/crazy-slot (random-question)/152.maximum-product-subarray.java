/*
 * @lc app=leetcode id=152 lang=java
 *
 * [152] Maximum Product Subarray
 */

// @lc code=start
class Solution {
    public int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int n = nums.length;
        int[] maxDp = new int[n];
        int[] minDp = new int[n];
        maxDp[0] = nums[0];
        minDp[0] = nums[0];
        int maxProuct = nums[0];
        for (int i = 1; i < n; i++) {
            maxDp[i] = Math.max(maxDp[i - 1] * nums[i], Math.max(minDp[i - 1] * nums[i], nums[i]));
            minDp[i] = Math.min(maxDp[i - 1] * nums[i], Math.min(minDp[i - 1] * nums[i], nums[i]));
            maxProuct = Math.max(maxProuct, maxDp[i]);
        }
        return maxProuct;
    }
}
// @lc code=end

// maxDp[i] is the max Product when we chose ith element for subarray
// minDp[i] is the min Product when we chose ith element for subarray
// maxDp[i] = max(maxDp[i - 1] * nums[i], minDp[i - 1] * nums[i], nums[i])
// minDp[i] = min(maxDp[i - 1] * nums[i], minDp[i - 1] * nums[i], nums[i])

// max 2 -5, 20, 8. 24
// min 2. -10, -2, -80,
