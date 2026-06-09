/*
 * @lc app=leetcode id=1143 lang=java
 *
 * [1143] Longest Common Subsequence
 */

// @lc code=start
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        int[] prev = new int[n + 1];
        int[] curr = new int[n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    curr[j] = prev[j - 1] + 1;
                } else {
                    curr[j] = Math.max(prev[j], curr[j - 1]);
                }
            }
            prev = curr.clone();
        }
        return prev[n];
    }
}
// @lc code=end

// dp[i][j]の定義：text1のi文字目までと、text2のj文字目までのLCSの長さ。
// 遷移式：text1のi文字目とtext2のj文字目が等しい場合、
// dp[i][j] = dp[i-1][j-1] + 1
// それ以外の場合
// dp[i][j] = max(dp[i][j-1],dp[i-1][j])
