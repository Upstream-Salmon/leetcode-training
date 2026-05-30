/*
 * @lc app=leetcode id=1143 lang=java
 *
 * [1143] Longest Common Subsequence
 */

// @lc code=start
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length() + 1][text2.length() + 1];
        for (int i = 1; i <= text1.length(); i++) {
            for (int j = 1; j <= text2.length(); j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[text1.length()][text2.length()];
    }
}
// @lc code=end

// dp[i][j]の定義：text1のi文字目までとtext2のj文字目までで共通する部分文字列長
// 遷移式：dp[i][j]
// i文字目とj文字目が同じ場合、dp[i][j] = dp[i-1][j-1]+1;
// それ以外の場合、dp[i][j] = max(dp[i-1][j],dp[i][j-1]);
