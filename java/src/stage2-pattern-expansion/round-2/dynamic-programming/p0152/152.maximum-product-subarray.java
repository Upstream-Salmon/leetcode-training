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
        int[] max_dp = new int[n];
        int[] min_dp = new int[n];
        int result = nums[0];
        max_dp[0] = nums[0];
        min_dp[0] = nums[0];
        for (int i = 1; i < n; i++) {
            max_dp[i] =
                    Math.max(nums[i], Math.max(max_dp[i - 1] * nums[i], min_dp[i - 1] * nums[i]));
            min_dp[i] =
                    Math.min(nums[i], Math.min(min_dp[i - 1] * nums[i], max_dp[i - 1] * nums[i]));
            result = Math.max(result, max_dp[i]);
        }
        return result;
    }
}
// @lc code=end

// dp[i]の定義：インデックスiを末尾とする最大の積
// 遷移式：dp[i] = max(maxdp[i-1],maxdp[i-1]*nums[i],mindp[i-1]*nums[i])
