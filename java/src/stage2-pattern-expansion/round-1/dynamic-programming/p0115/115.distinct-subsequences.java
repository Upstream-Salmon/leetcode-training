/*
 * @lc app=leetcode id=115 lang=java
 *
 * [115] Distinct Subsequences
 */

// @lc code=start
class Solution {
    public int numDistinct(String s, String t) {
        if (s == null || s.isEmpty() || s.length() < t.length())
            return 0;
        int[][] dp = new int[s.length() + 1][t.length() + 1];
        for (int i = 0; i <= s.length(); i++) {
            dp[i][0] = 1;
        }
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 1; j <= t.length(); j++) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[s.length()][t.length()];
    }
}
// @lc code=end

// 状態定義 dp[i][j]:sのi文字目まででtのj文字を作成する通りの数。
// 遷移式
// s.charAt(i-1)==t.chaAt(j-1)の時
// dp[i][j] = dp[i-1][j-1]+dp[i-1][j]
// それ以外の場合
// dp[i][j]=dp[i-1][j]
