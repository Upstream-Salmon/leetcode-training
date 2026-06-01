/*
 * @lc app=leetcode id=115 lang=java
 *
 * [115] Distinct Subsequences
 */

// @lc code=start
class Solution {
    public int numDistinct(String s, String t) {
        int n1 = s.length(), n2 = t.length();
        if (n1 < n2)
            return 0;
        int[][] dp = new int[n1 + 1][n2 + 1];
        for (int i = 0; i <= n1; i++)
            dp[i][0] = 1;
        for (int i = 1; i <= n1; i++) {
            for (int j = 1; j <= n2; j++) {
                dp[i][j] = dp[i - 1][j];
                if (s.charAt(i - 1) == t.charAt(j - 1))
                    dp[i][j] += dp[i - 1][j - 1];
            }
        }
        return dp[n1][n2];
    }
}
// @lc code=end

// dp[i][j]の定義：sの前半i文字でtの前半j文字を作成するパターン数
// 遷移式：dp[i][j]
// sのi文字目とtのj文字目が等しい場合、dp[i][j] = dp[i-1][j-1]+dp[i-1][j]
// それ以外、dp[i][j] = dp[i-1][j]
