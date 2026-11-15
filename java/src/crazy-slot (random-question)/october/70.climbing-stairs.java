/*
 * @lc app=leetcode id=70 lang=java
 *
 * [70] Climbing Stairs
 */

// @lc code=start
class Solution {
    public int climbStairs(int n) {
        int prev2 = 1;
        int prev1 = 1;
        for (int i = 2; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
// @lc code=end

// dp[n] : n段目に到達するパターン数。
// dp[n] = dp[n-1] + dp[n-2]

// n = 3
// 3 : 3
// 2 : 2
// 1 : 1
// 0 : 1

// i=2
// dp[2] = dp[1] + dp[0] = 1 + 1 =2;
// dp[3] = 3