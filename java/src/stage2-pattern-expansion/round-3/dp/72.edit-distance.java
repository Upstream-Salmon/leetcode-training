/*
 * @lc app=leetcode id=72 lang=java
 *
 * [72] Edit Distance
 */

// @lc code=start
class Solution {
    public int minDistance(String word1, String word2) {
        int n1 = word1.length(), n2 = word2.length();
        int[] prev = new int[n2 + 1];
        int[] curr = new int[n2 + 1];
        prev[0] = 0;
        for (int j = 1; j <= n2; j++) {
            prev[j] = prev[j - 1] + 1;
        }
        for (int i = 1; i <= n1; i++) {
            curr[0] = prev[0] + 1;
            for (int j = 1; j <= n2; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    curr[j] = prev[j - 1];
                } else {
                    curr[j] = 1 + Math.min(prev[j], Math.min(prev[j - 1], curr[j - 1]));
                }
            }
            prev = curr.clone();
        }
        return prev[n2];
    }
}
// @lc code=end

// dp[i][j]の定義：word1のi文字目までを、word2のj文字目までの編集距離
// 遷移式：i文字目とj文字目が等しい場合、dp[i][j] = dp[i-1][j-1]
// それ以外の場合、dp[i][j]は以下の最小値
// delert -> dp[i-1][j] + 1
// replace -> dp[i-1][j-1] + 1
// insert -> dp[i][j-1] + 1
