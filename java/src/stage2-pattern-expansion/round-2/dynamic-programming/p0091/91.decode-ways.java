/*
 * @lc app=leetcode id=91 lang=java
 *
 * [91] Decode Ways
 */

// @lc code=start
class Solution {
    public int numDecodings(String s) {
        if (s == null)
            return 0;
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            int one = s.charAt(i - 1) - '0';
            if (one >= 1 && one <= 9) {
                dp[i] += dp[i - 1];
            }
            if (i >= 2) {
                int ten = s.charAt(i - 2) - '0';
                int total = ten * 10 + one;
                if (total >= 10 && total <= 26) {
                    dp[i] += dp[i - 2];
                }
            }
        }
        return dp[n];
    }
}
// @lc code=end

// dp[i]の定義：i文字目までで何通りか。
// 遷移式：
// i文字目1つを使うパターン。
// 1<=s.charAt(i)<=9 の場合、dp[i] += dp[i-1]
// i-1文字目とi文字目で2桁使うパターン
// 1<=s.substring(i-2,i)<=26の場合、dp[i] += dp[i-2]
