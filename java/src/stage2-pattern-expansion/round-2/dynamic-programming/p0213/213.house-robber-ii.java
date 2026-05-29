/*
 * @lc app=leetcode id=213 lang=java
 *
 * [213] House Robber II
 */

// @lc code=start
class Solution {
    public int rob(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;
        int n = nums.length;
        if (n == 1)
            return nums[0];
        if (n == 2)
            return Math.max(nums[0], nums[1]);
        int[] dpA = new int[n];
        int[] dpB = new int[n];
        dpA[0] = nums[0];
        dpA[1] = Math.max(nums[0], nums[1]);
        dpB[1] = nums[1];
        dpB[2] = Math.max(nums[1], nums[2]);
        for (int i = 2; i < n - 1; i++) {
            dpA[i] = Math.max(dpA[i - 2] + nums[i], dpA[i - 1]);
        }
        for (int i = 3; i < n; i++) {
            dpB[i] = Math.max(dpB[i - 2] + nums[i], dpB[i - 1]);
        }
        return Math.max(dpA[n - 2], dpB[n - 1]);
    }
}
// @lc code=end

// dp[i]の定義:インデックスiまで考慮した際の最大利益
// 遷移式 dp[i] = max(dp[i-2]+nums[i],dp[i-1])
