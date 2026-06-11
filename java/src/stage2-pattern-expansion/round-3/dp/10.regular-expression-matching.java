/*
 * @lc app=leetcode id=10 lang=java
 *
 * [10] Regular Expression Matching
 */

// @lc code=start
class Solution {
    public boolean isMatch(String s, String p) {
        int n1 = s.length(), n2 = p.length();
        boolean[][] dp = new boolean[n1 + 1][n2 + 1];
        dp[0][0] = true;
        for (int j = 2; j <= n2; j++) {
            dp[0][j] = dp[0][j - 2] && p.charAt(j - 1) == '*';
        }
        for (int i = 1; i <= n1; i++) {
            for (int j = 1; j <= n2; j++) {
                if (s.charAt(i - 1) == p.charAt(j - 1) || p.charAt(j - 1) == '.') {
                    dp[i][j] = dp[i - 1][j - 1];
                } else if (p.charAt(j - 1) == '*') {
                    if (p.charAt(j - 2) == s.charAt(i - 1) || p.charAt(j - 2) == '.') {
                        dp[i][j] = dp[i][j - 2] || dp[i - 1][j];
                    } else {
                        dp[i][j] = dp[i][j - 2];
                    }

                }
            }
        }
        return dp[n1][n2];
    }
}
// @lc code=end

// dp[i][j]の定義：sのi文字目までがpのj文字目までのパターンに一致しているかどうか。
// 遷移式：
// sのi文字目とpのj文字目が一致していた場合、又はpのj文字目が'.'の場合、 dp[i][j] = dp[i-1][j-1]
// pのj文字目が'*'の場合。pのj-1文字目が'.'か、sのi文字目と一致している必要がある。
// dp[i][j-2] || dp[i-1][j]
