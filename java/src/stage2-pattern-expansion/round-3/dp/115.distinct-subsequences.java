/*
 * @lc app=leetcode id=115 lang=java
 *
 * [115] Distinct Subsequences
 */

// @lc code=start
class Solution {
    public int numDistinct(String s, String t) {
        int m = s.length(), n = t.length();
        if (m < n)
            return 0;
        int[][] dp = new int[m + 1][n + 1];
        dp[0][0] = 1;
        for (int i = 0; i <= m; i++)
            dp[i][0] = 1;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[m][n];
    }
}
// @lc code=end

// dp[i][j]の定義：tのj文字目までが作成できる、sのi文字目までで作成できる部分文字列の組合せ
// 遷移式：sのi文字目とtのj文字目が等しい場合、dp[i][j] = dp[i-1][j-1] + dp[i-1][j];
// それ以外の場合、dp[i][j] = dp[i-1][j]
