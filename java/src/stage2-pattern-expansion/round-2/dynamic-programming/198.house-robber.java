/*
 * @lc app=leetcode id=198 lang=java
 *
 * [198] House Robber
 */

// @lc code=start
class Solution {
    public int rob(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;
        int n = nums.length;
        if (n == 1)
            return nums[0];
        int prev2 = nums[0], prev1 = Math.max(nums[1], nums[0]);
        for (int i = 2; i < n; i++) {
            int curr = Math.max(prev2 + nums[i], prev1);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
// @lc code=end

// dp[i]の定義：インデックスiの家を最後に考慮した時の最大の利益
// 遷移式：dp[i] = max(dp[i-2]+nums[i],dp[i-1])
