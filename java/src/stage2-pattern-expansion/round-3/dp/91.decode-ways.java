/*
 * @lc app=leetcode id=91 lang=java
 *
 * [91] Decode Ways
 */

// @lc code=start
class Solution {
    public int numDecodings(String s) {
        if (s == null || s.isEmpty())
            return 0;
        char[] chars = s.toCharArray();
        if (chars[0] == '0')
            return 0;
        int n = s.length();
        if (n == 1)
            return 1;
        int prev2 = 1, prev1 = 1;
        for (int i = 2; i <= n; i++) {
            int one = chars[i - 1] - '0', ten = chars[i - 2] - '0', total = ten * 10 + one;
            int curr = 0;
            if (one > 0 && one <= 9)
                curr += prev1;
            if (total >= 10 && total <= 26)
                curr += prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
// @lc code=end

// dp[i]の定義：i文字目までのデコード方法が何通りあるか。
// 遷移式：i文字目が1-9だった場合、dp[i] += dp[i-1]
// 遷移式：i-1文字目とi文字目が10-26の間だった場合、dp[i] += dp[i-2];
