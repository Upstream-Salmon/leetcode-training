/*
 * @lc app=leetcode id=5 lang=java
 *
 * [5] Longest Palindromic Substring
 */

// @lc code=start
class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.isEmpty())
            return "";
        int n = s.length();
        if (n == 1)
            return s;
        if (n == 2)
            return s.charAt(0) == s.charAt(1) ? s : s.substring(0, 1);
        boolean[][] dp = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }
        int maxLen = 1, start = 0;
        for (int i = 0; i < n - 1; i++) {
            dp[i][i + 1] = s.charAt(i) == s.charAt(i + 1);
            if (dp[i][i + 1]) {
                maxLen = 2;
                start = i;
            }
        }
        for (int len = 3; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i + 1][j - 1];
                    if (dp[i][j]) {
                        maxLen = j - i + 1;
                        start = i;
                    }
                }
            }
        }
        return s.substring(start, start + maxLen);
    }
}
// @lc code=end

// dp[i][j]の定義：インデックスiからjまでが回文であるかどうか
// 遷移式：i文字目とj文字目が等しい場合 -> dp[i][j] = dp[i+1][j-1];
// それ以外：dp[i][j] = false;
