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
        int n = nums.length;
        if (n == 1)
            return nums[0];
        int[] maxDp = new int[n];
        int[] minDp = new int[n];
        maxDp[0] = nums[0];
        minDp[0] = nums[0];
        int max = nums[0];
        for (int i = 1; i < n; i++) {
            maxDp[i] = Math.max(nums[i], Math.max(maxDp[i - 1] * nums[i], minDp[i - 1] * nums[i]));
            minDp[i] = Math.min(nums[i], Math.min(maxDp[i - 1] * nums[i], minDp[i - 1] * nums[i]));
            max = Math.max(max, maxDp[i]);
        }
        return max;
    }
}
// @lc code=end

// maxDp[i]の定義：nums[i]を最後にかけた場合の積の最大値
// maxDp[i] = max(maxdp[i-1]*nums[i],mindp[i-1]*nums[i],nums[i])
// minDp[i]の定義：nums[i]を最後に使った場合の積の最小値
// mindp[i] = min(maxdp[i-1]*nums[i],mindp[i-1]*nums[i],nums[i])
