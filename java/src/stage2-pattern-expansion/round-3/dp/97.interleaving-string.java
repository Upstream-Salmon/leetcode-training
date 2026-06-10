/*
 * @lc app=leetcode id=97 lang=java
 *
 * [97] Interleaving String
 */

// @lc code=start
class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length(), n = s2.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        if (s3.length() != (m + n))
            return false;
        dp[0][0] = true;
        for (int i = 1; i <= m; i++) {
            dp[i][0] = s1.charAt(i - 1) == s3.charAt(i - 1) && dp[i - 1][0];
        }
        for (int j = 1; j <= n; j++) {
            dp[0][j] = s2.charAt(j - 1) == s3.charAt(j - 1) && dp[0][j - 1];
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                boolean fromS1 = (s1.charAt(i - 1) == s3.charAt(i + j - 1)) && dp[i - 1][j];
                boolean fromS2 = (s2.charAt(j - 1) == s3.charAt(i + j - 1)) && dp[i][j - 1];
                dp[i][j] = fromS1 || fromS2;
            }
        }
        return dp[m][n];
    }
}
// @lc code=end

// dp[i][j]の定義：s1のi文字までと、s2のj文字までで、s3のi＋j文字を作成できるかどうか。
// 遷移式：s3のi+j文字目がs1のi文字目と同じ場合、 dp[i][j] = dp[i-1][j]
// s3のi+j文字目がs2のj文字目と同じ場合、 dp[i][j] = dp[i][j-1]
// それ以外の場合、 false確定？
