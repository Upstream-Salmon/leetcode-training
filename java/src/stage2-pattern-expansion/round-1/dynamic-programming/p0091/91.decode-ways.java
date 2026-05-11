/*
 * @lc app=leetcode id=91 lang=java
 *
 * [91] Decode Ways
 */

// @lc code=start
class Solution {
    public int numDecodings(String s) {
        if (s == null || s.length() == 0)
            return 0;
        if (s.length() == 1)
            return s.charAt(0) != '0' ? 1 : 0;
        int[] dp = new int[s.length() + 1];
        dp[0] = 1;
        dp[1] = s.charAt(0) != '0' ? 1 : 0;
        for (int i = 2; i <= s.length(); i++) {
            int one = s.charAt(i - 1) - '0';
            int ten = s.charAt(i - 2) - '0';
            int total = ten * 10 + one;
            if (one != 0) {
                dp[i] += dp[i - 1];
            }

            if (total >= 10 && total <= 26) {
                dp[i] += dp[i - 2];
            }
        }
        return dp[s.length()];
    }
}
// @lc code=end

