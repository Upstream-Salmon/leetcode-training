/*
 * @lc app=leetcode id=62 lang=java
 *
 * [62] Unique Paths
 */

// @lc code=start

import static java.lang.Math.abs;
import java.util.Arrays;

class Solution {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] = dp[j] + dp[j - 1];
            }
        }
        return dp[n - 1];
    }
}
// @lc code=end

// dp[i][j]の定義：grid[i][j]に到達するためのユニークパス数。
// 遷移式：dp[i][j] = dp[i-1][j] + dp[i][j-1]
