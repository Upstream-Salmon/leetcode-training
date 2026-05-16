/*
 * @lc app=leetcode id=10 lang=java
 *
 * [10] Regular Expression Matching
 */

// @lc code=start
class Solution {
    public boolean isMatch(String s, String p) {
        if (s == null || p == null)
            return false;
        boolean[][] dp = new boolean[s.length() + 1][p.length() + 1];
        dp[0][0] = true;
        for (int j = 1; j <= p.length(); j++) {
            if (p.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 2];
            }
        }
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 1; j <= p.length(); j++) {
                if (s.charAt(i - 1) == p.charAt(j - 1) || p.charAt(j - 1) == '.') {
                    dp[i][j] = dp[i - 1][j - 1];
                } else if (p.charAt(j - 1) == '*') {
                    boolean condition1 = dp[i][j - 2];
                    boolean condition2 = false;
                    if (s.charAt(i - 1) == p.charAt(j - 2) || p.charAt(j - 2) == '.') {
                        condition2 = dp[i - 1][j];
                    }
                    dp[i][j] = condition1 || condition2;
                }
            }
        }
        return dp[s.length()][p.length()];
    }
}
// @lc code=end

// dp[i][j]の定義: sのi文字目までが pのj文字目までのパターンに一致するか。
// 遷移式
// s.charAt(i-1)==p.chaAt(j-1)の場合、もしくはp.charAt(j-1)が.の場合
// -> dp[i][j]=dp[i-1][j-1]
// s.charAt(i-1)!=p.charAt(j-1)の場合 -> dp[i][j]=false
// p.charAt(j-1)=='*'の場合
// *を0回使用とする場合 -> dp[i][j]=dp[i][j-2]
// *を1回以上使用とする場合 -> dp[i][j]=

