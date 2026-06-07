/*
 * @lc app=leetcode id=213 lang=java
 *
 * [213] House Robber II
 */

// @lc code=start
class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 0)
            return 0;
        if (n == 1)
            return nums[0];
        if (n == 2)
            return Math.max(nums[0], nums[1]);
        return Math.max(helper(nums, 0, n - 1), helper(nums, 1, n));
    }

    private int helper(int[] nums, int start, int end) {
        if (start >= end)
            return 0;
        if (start + 1 == end)
            return nums[start];
        int prev2 = nums[start], prev1 = Math.max(nums[start], nums[start + 1]);
        for (int i = start + 2; i < end; i++) {
            int curr = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
// @lc code=end

// もし0を盗んだら、n-1は盗めない。もしnを盗んだら、0は盗めない。->世界線が独立
// dp[i]の定義：iまでを考慮に入れた場合の最大利益
// 遷移式：dp[i]=max(dp[i-1],dp[i-2]+nums[i])
